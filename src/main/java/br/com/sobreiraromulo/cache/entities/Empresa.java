package br.com.sobreiraromulo.cache.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Empresa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private Long id;

    private String nome;

    public Empresa() {
    }

    public Empresa(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    
}