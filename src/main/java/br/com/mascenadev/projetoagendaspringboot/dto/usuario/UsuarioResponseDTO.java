package br.com.mascenadev.projetoagendaspringboot.dto.usuario;

import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.entity.enums.Genero;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Schema(
        name = "UsuarioResponseDTO",
        description = "Dados para resposta do usuário"
)
public record UsuarioResponseDTO(

        @Schema(
                description = "UUID do usuário",
                example = "123e4567-e89b-12d3-a456-426614174000"
        )
        UUID uuid,

        @Schema(
                description = "Nome do usuário",
                example = "João Red"
        )
        String nome,

        @Schema(
                description = "Email do usuário",
                example = "joao.red@example.com"
        )
        String email,

        @Schema(
                description = "Telefone do usuário",
                example = "(11) 99999-9999"
        )
        String telefone,

        @Schema(
                description = "Gênero do usuário",
                implementation = Genero.class
        )
        Genero genero,

        @Schema(
                description = "Descrição do gênero",
                example = "Masculino"
        )
        String descricaoGenero,

        @Schema(
                description = "Data de criação do usuário",
                example = "2023-01-01T00:00:00Z"
        )
        Instant dataCriacao,

        @Schema(
                description = "Data de atualização do usuário",
                example = "2023-01-01T00:00:00Z"
        )
        Instant dataAtualizacao,

        @Schema(
                description = "Lista de contatos do usuário",
                implementation = ContatoResponseDTO.class
        )
        List<ContatoResponseDTO> contatos) {

    public UsuarioResponseDTO {

        contatos = contatos == null ? List.of() : List.copyOf(contatos);
    }
}
