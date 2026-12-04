package br.com.mascenadev.projetoagendaspringboot.dto.usuario;

import br.com.mascenadev.projetoagendaspringboot.entity.enums.Genero;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(
        name = "UsuarioRequestDTO",
        description = "Dados para requisição de criação de um usuário"
)
public record UsuarioRequestDTO(

        @Schema(
                description = "Nome do usuário",
                example = "João Red"
        )
        @NotBlank(message = "O nome é obrigatório")
        @Size(min = 3, max = 150, message = "Nome deve ter entre 3 e 150 caracteres")
        String nome,

        @Schema(
                description = "Email do usuário",
                example = "joao.red@example.com"
        )
        @NotBlank(message = "O email é obrigatório")
        @Size(max = 150, message = "Email deve ter no máximo 150 caracteres")
        String email,

        @Schema(
                description = "Telefone do usuário",
                example = "(11) 99999-9999"
        )
        @NotBlank(message = "O telefone é obrigatório")
        @Size(max = 20, message = "Telefone deve ter no máximo 20 caracteres")
        String telefone,

        @Schema(
                description = "Senha do usuário",
                example = "senha123"
        )
        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 8, max = 255, message = "Senha deve ter entre 8 e 255 caracteres")
        String senha,

        @Schema(
                description = "Gênero do usuário",
                implementation = Genero.class,
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "O gênero é obrigatório")
        Genero genero
) {
}
