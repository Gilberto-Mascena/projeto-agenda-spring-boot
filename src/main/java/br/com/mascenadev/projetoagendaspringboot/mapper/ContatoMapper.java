package br.com.mascenadev.projetoagendaspringboot.mapper;

import br.com.mascenadev.projetoagendaspringboot.dto.contato.AtualizarContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.entity.Contato;
import org.springframework.stereotype.Component;

@Component
@SuppressWarnings("DuplicatedCode")
public class ContatoMapper {

    public Contato toEntity(ContatoRequestDTO dto) {

        if (dto == null) return null;

        Contato contato = new Contato();
        if (dto.nome() != null) contato.setNome(dto.nome());
        if (dto.email() != null) contato.setEmail(dto.email().trim().toLowerCase());
        if (dto.telefone() != null) contato.setTelefone(dto.telefone().trim());
        if (dto.genero() != null) contato.setGenero(dto.genero());
        return contato;
    }

    public ContatoResponseDTO toResponseDTO(Contato contato) {

        if (contato == null) return null;

        return new ContatoResponseDTO(
                contato.getUuid(),
                contato.getNome(),
                contato.getEmail(),
                contato.getTelefone(),
                contato.getGenero(),
                contato.getGenero() != null ? contato.getGenero().getDescricao() : null,
                contato.getUsuario().getUuid(),
                contato.getDataCriacao(),
                contato.getDataAtualizacao()
        );
    }

    public void atualizarContato(AtualizarContatoRequestDTO dto, Contato contato) {

        if (dto == null || contato == null) return;

        if (dto.nome() != null) contato.setNome(dto.nome());
        if (dto.email() != null) contato.setEmail(dto.email().trim().toLowerCase());
        if (dto.telefone() != null) contato.setTelefone(dto.telefone().trim());
        if (dto.genero() != null) contato.setGenero(dto.genero());
    }
}
