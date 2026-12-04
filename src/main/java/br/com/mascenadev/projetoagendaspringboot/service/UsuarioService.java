package br.com.mascenadev.projetoagendaspringboot.service;

import br.com.mascenadev.projetoagendaspringboot.dto.usuario.AtualizarUsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.entity.Usuario;
import br.com.mascenadev.projetoagendaspringboot.exception.BusinessException;
import br.com.mascenadev.projetoagendaspringboot.mapper.UsuarioMapper;
import br.com.mascenadev.projetoagendaspringboot.message.EmailMessages;
import br.com.mascenadev.projetoagendaspringboot.message.UsuarioMessage;
import br.com.mascenadev.projetoagendaspringboot.repository.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioService(UsuarioRepository repository, UsuarioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public UsuarioResponseDTO salvar(UsuarioRequestDTO dto) {

        String emailLimpo = normalizarEmailObrigatorio(dto.email());

        if (repository.existsByEmail(emailLimpo)) {
            throw new BusinessException(EmailMessages.EMAIL_JA_CADASTRADO);
        }

        Usuario usuario = mapper.toEntity(dto);
        usuario.setEmail(emailLimpo);
        Usuario usuarioSalvo = repository.save(usuario);
        return mapper.toResponseDTO(usuarioSalvo);

    }

    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> listar(Pageable paginacao) {

        return repository.findAll(paginacao)
                .map(mapper::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(UUID id) {
        Usuario usuario = buscarEntidadePorId(id);
        return mapper.toResponseDTO(usuario);
    }

    @Transactional
    public UsuarioResponseDTO atualizar(AtualizarUsuarioRequestDTO dto, UUID id) {

        Usuario usuario = buscarEntidadePorId(id);

        if (dto.email() != null) {
            String emailLimpo = normalizarEmailObrigatorio(dto.email());

            if (repository.existsByEmailAndUuidNot(emailLimpo, id)) {
                throw new BusinessException(EmailMessages.EMAIL_JA_CADASTRADO);
            }
            usuario.setEmail(emailLimpo);
        }

        mapper.atualizarUsuario(dto, usuario);
        return mapper.toResponseDTO(usuario);
    }

    @Transactional
    public void excluir(UUID id) {

        Usuario usuario = buscarEntidadePorId(id);
        repository.delete(usuario);
    }

    protected Usuario buscarEntidadePorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException(UsuarioMessage.USUARIO_NAO_ENCONTRADO));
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
