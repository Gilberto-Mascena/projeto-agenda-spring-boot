package br.com.mascenadev.projetoagendaspringboot.dto;

import java.util.UUID;

public record ContatoResponseDTO(
        UUID uuid,
        String nome,
        String email,
        String telefone
) {
}
