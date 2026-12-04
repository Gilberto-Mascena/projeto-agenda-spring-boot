package br.com.mascenadev.projetoagendaspringboot.dto.usuario;

import br.com.mascenadev.projetoagendaspringboot.entity.enums.Genero;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Schema(
        name = "AtualizarUsuarioRequestDTO",
        description = "Dados para requisição de atualização de um usuário"
)
public record AtualizarUsuarioRequestDTO(

        @Schema(
                description = "Nome do usuário",
                example = "João da Silva"
        )
        @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
        String nome,

        @Schema(
                description = "Email do usuário",
                example = "joao.silva@example.com"
        )
        @Email(message = "Email inválido")
        @Size(max = 150, message = "Email deve ter no máximo 150 caracteres")
        String email,

        @Schema(
                description = "Telefone do usuário",
                example = "(11) 99999-9999"
        )
        @Size(max = 20, message = "Telefone deve ter no máximo 20 caracteres")
        String telefone,

        @Schema(
                description = "Senha do usuário",
                example = "senha123"
        )
        @Size(min = 8, max = 100, message = "Senha deve ter entre 8 e 100 caracteres")
        String senha,

        @Schema(
                description = "Gênero do usuário",
                implementation = Genero.class,
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        Genero genero
) {
}
