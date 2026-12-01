package br.com.mascenadev.projetoagendaspringboot.message;

import br.com.mascenadev.projetoagendaspringboot.interfaces.MessageBase;
import lombok.Getter;

@Getter
public enum EmailMessages implements MessageBase {

    EMAIL_JA_CADASTRADO("EMAIL_001", "Já existe um contato cadastrado com este e-mail."),
    EMAIL_E_OBRIGATORIO("EMAIL_002", "O e-mail é obrigatório e não pode estar em branco.");

    private final String codigo;
    private final String mensagem;

    EmailMessages(String codigo, String mensagem) {

        this.codigo = codigo;
        this.mensagem = mensagem;
    }
}
