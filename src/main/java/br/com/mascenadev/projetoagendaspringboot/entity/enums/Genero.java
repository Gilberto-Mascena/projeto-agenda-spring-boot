package br.com.mascenadev.projetoagendaspringboot.entity.enums;

import br.com.mascenadev.projetoagendaspringboot.exception.BusinessException;
import br.com.mascenadev.projetoagendaspringboot.message.GeneroMenssage;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum Genero {

    M("Masculino"),
    F("Feminino");

    private final String descricao;

    Genero(String descricao) {
        this.descricao = descricao;
    }

    @JsonCreator
    public static Genero toValue(String valor) {

        if (valor == null || valor.isBlank()) {
            return null;
        }

        String valorLimpo = valor.trim();

        for (Genero genero :
                Genero.values()) {
            if (genero.name().equalsIgnoreCase(valorLimpo) || genero.getDescricao().equalsIgnoreCase(valorLimpo)) {
                return genero;
            }
        }
        throw new BusinessException(GeneroMenssage.GENERO_INVALIDO);
    }

    @JsonValue
    public String getCode() {
        return this.name();
    }
}

