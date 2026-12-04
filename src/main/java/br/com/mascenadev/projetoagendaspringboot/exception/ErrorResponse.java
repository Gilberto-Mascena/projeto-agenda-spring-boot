package br.com.mascenadev.projetoagendaspringboot.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(
        name = "ErrorResponse",
        description = "Representa a resposta de erro retornada pela API em caso de falha"
)
public record ErrorResponse(

        @Schema(
                description = "Data e hora do erro",
                example = "2023-07-01T12:34:56Z")
        Instant dataHora,

        @Schema(
                description = "Código de status HTTP",
                example = "400"
        )
        Integer status,

        @Schema(
                description = "Código interno do erro",
                example = "GLOB_001"
        )
        String codigo,

        @Schema(
                description = "Título resumido do erro",
                example = "Erro de validação"
        )
        String erro,

        @Schema(
                description = "Mensagem geral do erro",
                example = "Ocorreu um erro interno no servidor."
        )
        String mensagem,

        @Schema(
                description = "Caminho da requisição que gerou o erro",
                example = "/api/usuarios"
        )
        String caminho
) {
}
