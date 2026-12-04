package br.com.mascenadev.projetoagendaspringboot.doc;

import br.com.mascenadev.projetoagendaspringboot.dto.usuario.AtualizarUsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Usuários",
        description = "Endpoint para gerenciamento de usuários")
@RequestMapping("/api/usuarios")
public interface UsuarioControllerDoc {

    @Operation(
            summary = "Salvar usuário",
            description = "Salva um novo usuário")
    @PostMapping
    ResponseEntity<UsuarioResponseDTO> salvar(@Valid @RequestBody UsuarioRequestDTO request);

    @Operation(
            summary = "Listar usuários",
            description = "Lista todos os usuários, com suporte a paginação")
    @GetMapping
    ResponseEntity<Page<UsuarioResponseDTO>> listar(@PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao);

    @Operation(
            summary = "Buscar usuário por ID",
            description = "Busca um usuário específico pelo ID")
    @GetMapping("/{id}")
    ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable UUID id);

    @Operation(
            summary = "Atualizar usuário",
            description = "Atualiza um usuário específico pelo ID")
    @PutMapping("/{id}")
    ResponseEntity<UsuarioResponseDTO> atualizar(@PathVariable UUID id, @Valid @RequestBody AtualizarUsuarioRequestDTO request);

    @Operation(
            summary = "Excluir usuário",
            description = "Exclui um usuário específico pelo ID")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> excluir(@PathVariable UUID id);
}
