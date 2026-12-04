package br.com.mascenadev.projetoagendaspringboot.controller;

import br.com.mascenadev.projetoagendaspringboot.doc.UsuarioControllerDoc;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.AtualizarUsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioRequestDTO;
import br.com.mascenadev.projetoagendaspringboot.dto.usuario.UsuarioResponseDTO;
import br.com.mascenadev.projetoagendaspringboot.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
public class UsuarioController implements UsuarioControllerDoc {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<UsuarioResponseDTO> salvar(@Valid @RequestBody UsuarioRequestDTO request) {

        UsuarioResponseDTO response = service.salvar(request);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.uuid())
                .toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @Override
    public ResponseEntity<Page<UsuarioResponseDTO>> listar(@PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        return ResponseEntity.ok(service.listar(paginacao));
    }

    @Override
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable UUID id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @Override
    public ResponseEntity<UsuarioResponseDTO> atualizar(@PathVariable UUID id, @Valid @RequestBody AtualizarUsuarioRequestDTO request) {
        return ResponseEntity.ok(service.atualizar(request, id));
    }

    @Override
    public ResponseEntity<Void> excluir(@PathVariable UUID id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}