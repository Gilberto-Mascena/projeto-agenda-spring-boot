package br.com.mascenadev.projetoagendaspringboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tb_contato")
@NoArgsConstructor
@Getter
@Setter
public class Contato extends EntidadeBase {

    @Column(name = "uuid", updatable = false, nullable = false)
    private UUID uuid;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @Column(name = "telefone", nullable = false)
    private String telefone;

    @Builder
    public Contato(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    private Class<?> effectiveClass() {
        return this instanceof HibernateProxy proxy
                ? proxy.getHibernateLazyInitializer().getPersistentClass()
                : this.getClass();
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy proxy
                ? proxy.getHibernateLazyInitializer().getPersistentClass()
                : o.getClass();
        Class<?> thisEffectiveClass = effectiveClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Contato that = (Contato) o;
        return email != null && Objects.equals(email, that.email);
    }

    @Override
    public final int hashCode() {
        return email != null ? email.hashCode() : effectiveClass().hashCode();
    }
}
