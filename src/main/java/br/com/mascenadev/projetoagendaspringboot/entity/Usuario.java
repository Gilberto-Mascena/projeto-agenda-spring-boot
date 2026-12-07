package br.com.mascenadev.projetoagendaspringboot.entity;

import br.com.mascenadev.projetoagendaspringboot.entity.enums.Genero;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@SuperBuilder
@Entity
@Table(name = "tb_usuario")
@NoArgsConstructor
@Getter
@Setter
public class Usuario extends EntidadeBase {

    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "telefone", nullable = false, length = 20)
    private String telefone;

    @Column(name = "senha", nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(name = "genero", nullable = false, length = 20)
    private Genero genero;

    @Builder.Default
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Contato> contatos = new ArrayList<>();

    public Usuario(String nome, String email, String telefone, String senha, Genero genero) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;
        this.genero = genero;
        this.contatos = new ArrayList<>();
    }

    public void addContato(Contato contato) {

        if (contato == null) return;
        contatos.add(contato);
        contato.setUsuario(this);
    }

    public void removeContato(Contato contato) {

        if (contato == null) return;
        contatos.remove(contato);
        contato.setUsuario(null);
    }
}
