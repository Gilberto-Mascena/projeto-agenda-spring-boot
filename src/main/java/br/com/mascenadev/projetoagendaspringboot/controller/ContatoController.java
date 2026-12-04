package br.com.mascenadev.projetoagendaspringboot.controller;

import br.com.mascenadev.projetoagendaspringboot.doc.ContatoControllerDoc;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.AtualizarContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.contato.ContatoResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.service.ContatoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
public class ContatoController implements ContatoControllerDoc {

    private final ContatoService contatoService;

    public ContatoController(ContatoService contatoService) {
        this.contatoService = contatoService;
    }

    @Override
    public ResponseEntity<ContatoResponseDTO> salvar(@RequestParam UUID usuarioId, @RequestBody @Valid ContatoRequestDTO request) {

        ContatoResponseDTO response = contatoService.salvar(usuarioId, request);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.uuid())
                .toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @Override
    public ResponseEntity<Page<ContatoResponseDTO>> listar(@RequestParam UUID usuarioId, @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        return ResponseEntity.ok(contatoService.listar(usuarioId, paginacao));
    }

    @Override
    public ResponseEntity<ContatoResponseDTO> buscarPorId(@RequestParam UUID usuarioId, @PathVariable UUID id) {

        return ResponseEntity.ok(contatoService.buscarPorId(usuarioId, id));
    }

    @Override
    public ResponseEntity<Page<ContatoResponseDTO>> buscaGlobal(@RequestParam UUID usuarioId, @RequestParam(required = false) String termo, @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        return ResponseEntity.ok(contatoService.buscaGlobal(usuarioId, termo, paginacao));
    }

    @Override
    public ResponseEntity<ContatoResponseDTO> atualizar(@RequestParam UUID usuarioId, @PathVariable UUID id, @RequestBody @Valid AtualizarContatoRequestDTO request) {

        return ResponseEntity.ok(contatoService.atualizar(usuarioId, id, request));
    }

    @Override
    public ResponseEntity<Void> excluir(@RequestParam UUID usuarioId, @PathVariable UUID id) {

        contatoService.excluir(usuarioId, id);
        return ResponseEntity.noContent().build();
    }
}