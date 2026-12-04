package br.com.mascenadev.projetoagendaspringboot.message;

import br.com.mascenadev.projetoagendaspringboot.interfaces.MessageBase;
import lombok.Getter;

@Getter
public enum UsuarioMessage implements MessageBase {

    USUARIO_NAO_ENCONTRADO("USUARIO_001", "Usuário não encontrado");

    private final String codigo;
    private final String mensagem;

    UsuarioMessage(String codigo, String mensagem) {

        this.codigo = codigo;
        this.mensagem = mensagem;
    }
}
