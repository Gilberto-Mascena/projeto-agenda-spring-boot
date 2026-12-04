package br.com.mascenadev.projetoagendaspringboot.service;

import br.com.mascenadev.projetoagendaspringboot.dto.contato.AtualizarContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.entity.Contato;
import br.com.mascenadev.projetoagendaspringboot.entity.Usuario;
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
    private final UsuarioService usuarioService;
    private final ContatoMapper mapper;

    public ContatoService(ContatoRepository repository,
                          UsuarioService usuarioService,
                          ContatoMapper mapper) {
        this.repository = repository;
        this.usuarioService = usuarioService;
        this.mapper = mapper;
    }

    @Transactional
    public ContatoResponseDTO salvar(UUID usuarioId, ContatoRequestDTO dto) {

        Usuario usuario = usuarioService.buscarEntidadePorId(usuarioId);
        String emailLimpo = normalizarEmailObrigatorio(dto.email());

        if (repository.existsByUsuarioUuidAndEmail(usuarioId, emailLimpo)) {
            throw new BusinessException(BusinessMessages.EMAIL_JA_CADASTRADO);
        }

        Contato contato = mapper.toEntity(dto);
        contato.setEmail(emailLimpo);
        usuario.addContato(contato);

        Contato contatoSalvo = repository.save(contato);
        return mapper.toResponseDTO(contatoSalvo);
    }

    @Transactional(readOnly = true)
    public Page<ContatoResponseDTO> listar(UUID usuarioId, Pageable paginacao) {
        usuarioService.buscarEntidadePorId(usuarioId);
        return repository.findAllByUsuarioUuid(usuarioId, paginacao)
                .map(mapper::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public ContatoResponseDTO buscarPorId(UUID usuarioId, UUID contatoId) {
        Contato contato = buscarContatoDoUsuario(usuarioId, contatoId);
        return mapper.toResponseDTO(contato);
    }

    @Transactional(readOnly = true)
    public Page<ContatoResponseDTO> buscaGlobal(UUID usuarioId, String termo, Pageable paginacao) {
        usuarioService.buscarEntidadePorId(usuarioId);

        if (termo == null || termo.isBlank()) {
            return Page.empty(paginacao);
        }

        String termoLimpo = termo.trim();

        if (termoLimpo.length() < 3) {
            throw new BusinessException(BusinessMessages.TERMO_BUSCA_CURTO);
        }

        return repository.buscaGlobal(usuarioId, termoLimpo, paginacao)
                .map(mapper::toResponseDTO);
    }

    @Transactional
    public ContatoResponseDTO atualizar(UUID usuarioId, UUID contatoId, AtualizarContatoRequestDTO dto) {

        Contato contato = buscarContatoDoUsuario(usuarioId, contatoId);
        String emailLimpo = normalizarEmailObrigatorio(dto.email());

        if (repository.existsByUsuarioUuidAndEmailAndUuidNot(usuarioId, emailLimpo, contatoId)) {
            throw new BusinessException(BusinessMessages.EMAIL_JA_CADASTRADO);
        }

        mapper.atualizarContato(dto, contato);
        contato.setEmail(emailLimpo);
        return mapper.toResponseDTO(contato);
    }

    @Transactional
    public void excluir(UUID usuarioId, UUID contatoId) {
        Contato contato = buscarContatoDoUsuario(usuarioId, contatoId);
        repository.delete(contato);
    }

    private Contato buscarContatoDoUsuario(UUID usuarioId, UUID contatoId) {
        Contato contato = repository.findById(contatoId)
                .orElseThrow(() -> new ObjectNotFoundException(BusinessMessages.CONTATO_NAO_ENCONTRADO));

        if (contato.getUsuario() == null || !usuarioId.equals(contato.getUsuario().getUuid())) {
            throw new ObjectNotFoundException(BusinessMessages.CONTATO_NAO_ENCONTRADO);
        }

        return contato;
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