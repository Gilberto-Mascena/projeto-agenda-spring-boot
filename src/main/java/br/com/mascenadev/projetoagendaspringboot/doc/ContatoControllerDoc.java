package br.com.mascenadev.projetoagendaspringboot.doc;

import br.com.mascenadev.projetoagendaspringboot.dto.contato.AtualizarContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Contatos",
        description = "Endpoint para gerenciamento de contatos")
@RequestMapping("/api/contatos")
public interface ContatoControllerDoc {

    @Operation(
            summary = "Salvar contato",
            description = "Salva um novo contato para o usuário especificado")
    @PostMapping
    ResponseEntity<ContatoResponseDTO> salvar(@RequestParam UUID usuarioId, @RequestBody @Valid ContatoRequestDTO request);

    @Operation(
            summary = "Listar contatos",
            description = "Lista todos os contatos do usuário especificado, com suporte a paginação")
    @GetMapping
    ResponseEntity<Page<ContatoResponseDTO>> listar(@RequestParam UUID usuarioId, Pageable paginacao);

    @Operation(
            summary = "Buscar contato por ID",
            description = "Busca um contato específico pelo ID")
    @GetMapping("/{id}")
    ResponseEntity<ContatoResponseDTO> buscarPorId(@RequestParam UUID usuarioId, @PathVariable UUID id);

    @Operation(
            summary = "Buscar contatos",
            description = "Busca contatos pelo termo de pesquisa")
    @GetMapping("/buscar")
    ResponseEntity<Page<ContatoResponseDTO>> buscaGlobal(@RequestParam UUID usuarioId, @RequestParam(required = false) String termo, Pageable paginacao);

    @Operation(
            summary = "Atualizar contato",
            description = "Atualiza um contato específico pelo ID")
    @PutMapping("/{id}")
    ResponseEntity<ContatoResponseDTO> atualizar(@RequestParam UUID usuarioId, @PathVariable UUID id, @RequestBody @Valid AtualizarContatoRequestDTO request);

    @Operation(
            summary = "Excluir contato",
            description = "Exclui um contato específico pelo ID")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> excluir(@RequestParam UUID usuarioId, @PathVariable UUID id);
}