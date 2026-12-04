package br.com.mascenadev.projetoagendaspringboot.exception;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "ValidationErrorDetails",
        description = "Representa os detalhes de um erro de validação"
)
public record ValidationErrorDetails(

        @Schema(
                description = "O campo que gerou o erro de validação",
                example = "nome"
        )
        String campo,

        @Schema(
                description = "A mensagem de erro de validação",
                example = "O campo nome é obrigatório"
        )
        String mensagem
) {
}
