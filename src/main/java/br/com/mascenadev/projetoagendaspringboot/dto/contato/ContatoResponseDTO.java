package br.com.mascenadev.projetoagendaspringboot.dto.contato;

import br.com.mascenadev.projetoagendaspringboot.entity.enums.Genero;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(
        name = "ContatoResponseDTO",
        description = "Dados para resposta de contato")
public record ContatoResponseDTO(

        @Schema(
                description = "ID único do contato (uuid)",
                example = "a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6d",
                format = "uuid"
        )
        UUID uuid,

        @Schema(
                description = "Nome do contato",
                example = "João Red"
        )

        String nome,
        @Schema(
                description = "Email do contato",
                example = "joao.red@example.com"
        )

        String email,
        @Schema(
                description = "Telefone do contato",
                example = "(11) 99999-9999"
        )
        String telefone,

        @Schema(
                description = "Descrição do gênero",
                implementation = Genero.class
        )
        Genero genero,

        @Schema(
                description = "Descrição amigável do gênero",
                example = "Masculino"
        )
        String descricaoGenero,

        @Schema(
                description = "ID único do usuário associado ao contato (uuid)",
                example = "f1e2d3c4-b5a6-7c8d-9e0f-1a2b3c4d5e6f",
                format = "uuid"
        )
        UUID usuarioId,

        @Schema(
                description = "Data de criação do contato",
                example = "2026-12-03 17:00:50.382174 +00:00"
        )
        Instant dataCriacao,

        @Schema(
                description = "Data de atualização do contato",
                example = "2026-12-03 17:00:50.382174 +00:00"
        )
        Instant dataAtualizacao
) {
}
