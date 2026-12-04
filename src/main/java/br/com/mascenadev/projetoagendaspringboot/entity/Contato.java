package br.com.mascenadev.projetoagendaspringboot.entity;

import br.com.mascenadev.projetoagendaspringboot.entity.enums.Genero;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@SuperBuilder
@Entity
@Table(name = "tb_contato")
@NoArgsConstructor
@Getter
@Setter
public class Contato extends EntidadeBase {

    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "telefone", nullable = false, length = 20)
    private String telefone;

    @Enumerated(EnumType.STRING)
    @Column(name = "genero", nullable = false, length = 20)
    private Genero genero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_uuid", nullable = false)
    private Usuario usuario;

    public Contato(String nome, String email, String telefone, Genero genero) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.genero = genero;
    }
}
