package br.com.mascenadev.projetoagendaspringboot.dto.contato;

import br.com.mascenadev.projetoagendaspringboot.entity.enums.Genero;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(
        name = "AtualizarContatoRequestDTO",
        description = "Dados para requisição de atualização de contato")
public record AtualizarContatoRequestDTO(

        @Schema(description = "Nome do contato",
                example = "João Red"
        )
        @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
        String nome,

        @Schema(description = "Email do contato",
                example = "joao.red@email.com"
        )
        @Size(max = 100, message = "Email deve ter no máximo 100 caracteres")
        String email,

        @Schema(description = "Telefone do contato",
                example = "(11) 91234-5678"
        )
        @Pattern(
                regexp = "\\(\\d{2}\\) \\d{4,5}-\\d{4}",
                message = "Telefone deve estar no formato (XX) XXXXX-XXXX ou (XX) XXXX-XXXX")
        @Size(max = 20, message = "Telefone deve ter no máximo 20 caracteres")
        String telefone,

        @Schema(description = "Gênero do contato",
                example = "M"
        )
        Genero genero
) {
}
