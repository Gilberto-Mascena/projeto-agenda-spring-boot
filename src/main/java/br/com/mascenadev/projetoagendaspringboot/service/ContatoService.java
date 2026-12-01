package br.com.mascenadev.projetoagendaspringboot.service;

import br.com.mascenadev.projetoagendaspringboot.dto.ContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.ContatoResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.entity.Contato;
import br.com.mascenadev.projetoagendaspringboot.exception.BusinessException;
import br.com.mascenadev.projetoagendaspringboot.exception.ObjectNotFoundException;
import br.com.mascenadev.projetoagendaspringboot.mapper.ContatoMapper;
import br.com.mascenadev.projetoagendaspringboot.message.BusinessMessages;
import br.com.mascenadev.projetoagendaspringboot.message.EmailMessages;
import br.com.mascenadev.projetoagendaspringboot.repository.ContatoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ContatoService {

    private final ContatoRepository repository;
    private final ContatoMapper mapper;

    public ContatoService(ContatoRepository repository, ContatoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public ContatoResponseDTO salvar(ContatoRequestDTO dto) {

        String emailLimpo = normalizarEmailObrigatorio(dto.email());

        if (repository.existsByEmail(emailLimpo)) {
            throw new BusinessException(BusinessMessages.EMAIL_JA_CADASTRADO);
        }

        Contato contato = mapper.toEntity(dto);
        contato.setEmail(emailLimpo);
        Contato contatoSalvo = repository.save(contato);
        return mapper.toResponseDTO(contatoSalvo);
    }

    @Transactional(readOnly = true)
    public Page<ContatoResponseDTO> listar(Pageable paginacao) {
        return repository.findAll(paginacao)
                .map(mapper::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public ContatoResponseDTO buscarPorId(UUID id) {
        Contato contato = buscarEntidadePorId(id);
        return mapper.toResponseDTO(contato);
    }

    @Transactional(readOnly = true)
    public Page<ContatoResponseDTO> buscaGlobal(String termo, Pageable paginacao) {
        if (termo == null || termo.isBlank()) {
            return Page.empty(paginacao);
        }

        String termoLimpo = termo.trim();

        if (termoLimpo.length() < 3) {
            throw new BusinessException(BusinessMessages.TERMO_BUSCA_CURTO);
        }

        return repository.buscaGlobal(termoLimpo, paginacao)
                .map(mapper::toResponseDTO);
    }

    @Transactional
    public ContatoResponseDTO atualizar(UUID id, ContatoRequestDTO dto) {

        String emailLimpo = normalizarEmailObrigatorio(dto.email());

        if (repository.existsByEmailAndUuidNot(emailLimpo, id)) {
            throw new BusinessException(BusinessMessages.EMAIL_JA_CADASTRADO);
        }

        Contato contato = buscarEntidadePorId(id);
        mapper.atualizarContato(dto, contato);
        contato.setEmail(emailLimpo);
        Contato contatoAtualizado = repository.save(contato);
        return mapper.toResponseDTO(contatoAtualizado);
    }

    @Transactional
    public void excluir(UUID id) {
        Contato contato = buscarEntidadePorId(id);
        repository.delete(contato);
    }

    private Contato buscarEntidadePorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException(BusinessMessages.CONTATO_NAO_ENCONTRADO));
    }

    private String normalizarEmailObrigatorio(String email) {

        if (email == null) {
            throw new BusinessException(EmailMessages.EMAIL_E_OBRIGATORIO);
        }

        String emailLimpo = email.trim().toLowerCase();
        if (emailLimpo.isEmpty()) {
            throw new BusinessException(EmailMessages.EMAIL_E_OBRIGATORIO);
        }
        return emailLimpo;
    }
}
