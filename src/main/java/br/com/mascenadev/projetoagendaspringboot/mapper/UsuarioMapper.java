package br.com.mascenadev.projetoagendaspringboot.mapper;

import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.AtualizarUsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.entity.Usuario;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequestDTO dto) {

        if (dto == null) return null;

        return Usuario.builder()
                .nome(dto.nome().trim())
                .email(dto.email().trim().toLowerCase())
                .telefone(dto.telefone().trim())
                .genero(dto.genero())
                .senha(dto.senha().trim())
                .build();
    }

    public UsuarioResponseDTO toResponseDTO(Usuario usuario) {

        if (usuario == null) return null;

        List<ContatoResponseDTO> contatosDTO = usuario.getContatos() == null
                ? List.of()
                : usuario.getContatos().stream()
                .map(contato -> new ContatoResponseDTO(
                        contato.getUuid(),
                        contato.getNome(),
                        contato.getEmail(),
                        contato.getTelefone(),
                        contato.getGenero(),
                        contato.getGenero() != null ? contato.getGenero().getDescricao() : null,
                        contato.getUsuario().getUuid(),
                        contato.getDataCriacao(),
                        contato.getDataAtualizacao())
                ).toList();

        return new UsuarioResponseDTO(
                usuario.getUuid(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getTelefone(),
                usuario.getGenero(),
                usuario.getGenero() != null ? usuario.getGenero().getDescricao() : null,
                usuario.getDataCriacao(),
                usuario.getDataAtualizacao(),
                contatosDTO
        );
    }

    public void atualizarUsuario(AtualizarUsuarioRequestDTO dto, Usuario usuario) {

        if (dto == null || usuario == null) return;

        if (dto.nome() != null && !dto.nome().isBlank()) usuario.setNome(dto.nome().trim());
        if (dto.email() != null) usuario.setEmail(dto.email().trim().toLowerCase());
        if (dto.telefone() != null && !dto.telefone().isBlank()) usuario.setTelefone(dto.telefone().trim());
        if (dto.senha() != null && !dto.senha().isBlank()) usuario.setSenha(dto.senha().trim());
        if (dto.genero() != null) usuario.setGenero(dto.genero());
    }
}
