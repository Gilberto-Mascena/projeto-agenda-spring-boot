package br.com.mascenadev.projetoagendaspringboot.doc;

import br.com.mascenadev.projetoagendaspringboot.dto.ContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.ContatoResponseDTO;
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
        name = "Contato",
        description = "Endpoint relacionado à gestão de contatos, incluindo criação, listagem, busca global e deleção.")
public interface ContatoControllerDoc {

    @Operation(
            summary = "Criar um novo contato",
            description = "Cria um novo contato com as informações fornecidas no corpo da requisição.")
    @PostMapping
    ResponseEntity<ContatoResponseDTO> salvar(@RequestBody @Valid ContatoRequestDTO request);

    @Operation(
            summary = "Listar todos os contatos",
            description = "Retorna uma lista de todos os contatos cadastrados em ordem alfabética pelo nome ascendente. Retorna lista vazia se não houver registros.")
    @GetMapping
    ResponseEntity<Page<ContatoResponseDTO>> listar(@PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao);

    @Operation(
            summary = "Buscar contato por ID",
            description = "Retorna os detalhes de um contato específico com base no ID fornecido.")
    @GetMapping("/{id}")
    ResponseEntity<ContatoResponseDTO> buscarPorId(@PathVariable UUID id);

    @Operation(
            summary = "Busca global de contatos",
            description = "Realiza uma busca global por contatos com base em um termo fornecido (nome, email ou telefone).")
    @GetMapping("/buscar")
    ResponseEntity<Page<ContatoResponseDTO>> buscaGlobal(@RequestParam(required = false) String termo, @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao);

    @Operation(
            summary = "Atualizar contato",
            description = "Atualiza as informações de um contato específico com base no ID fornecido.")
    @PutMapping("/{id}")
    ResponseEntity<ContatoResponseDTO> atualizar(@PathVariable UUID id, @RequestBody @Valid ContatoRequestDTO request);

    @Operation(
            summary = "Excluir contato",
            description = "Exclui um contato específico com base no ID fornecido.")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> excluir(@PathVariable UUID id);
}
