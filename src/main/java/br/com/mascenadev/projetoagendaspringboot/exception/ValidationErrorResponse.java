package br.com.mascenadev.projetoagendaspringboot.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

@Schema(
        name = "ValidationErrorResponse",
        description = "Representa a resposta de erro de validação de campos"
)
public record ValidationErrorResponse(

        @Schema(
                description = "Data e hora em que o erro ocorreu",
                example = "2026-12-04T21:53:24.165602233Z"
        )
        Instant dataHora,

        @Schema(
                description = "Código de status HTTP",
                example = "400"
        )
        Integer status,

        @Schema(
                description = "Código interno do erro",
                example = "GLOB_002"
        )
        String codigo,

        @Schema(
                description = "Título resumido do erro",
                example = "Erro de Validação"
        )
        String erro,

        @Schema(
                description = "Mensagem geral do erro de validação",
                example = "Erro de validação nos campos da requisição."
        )
        String mensagem,

        @Schema(
                description = "Caminho da requisição que gerou o erro",
                example = "/api/usuarios"
        )
        String caminho,

        @Schema(
                description = "Lista detalhada dos campos inválidos",
                example = """
                        [
                          {
                            "campo": "email",
                            "mensagem": "O email é obrigatório"
                          },
                          {
                            "campo": "nome",
                            "mensagem": "O nome é obrigatório"
                          }
                        ]
                        """
        )
        List<ValidationErrorDetails> erros
) {
}