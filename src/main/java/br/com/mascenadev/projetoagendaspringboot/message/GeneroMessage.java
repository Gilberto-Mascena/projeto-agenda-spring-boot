package br.com.mascenadev.projetoagendaspringboot.message;

import br.com.mascenadev.projetoagendaspringboot.interfaces.MessageBase;
import lombok.Getter;

@Getter
public enum GeneroMessage implements MessageBase {

    GENERO_INVALIDO("GENERO_001", "Gênero inválido.");

    private final String codigo;
    private final String mensagem;

    GeneroMessage(String codigo, String mensagem) {

        this.codigo = codigo;
        this.mensagem = mensagem;
    }
}
