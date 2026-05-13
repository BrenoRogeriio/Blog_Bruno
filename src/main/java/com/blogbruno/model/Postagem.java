package com.blogbruno.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "posts")
public class Postagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String conteudo;

    private String autor;
    private LocalDate data;

    // Alterado de int para Integer para evitar erro de valores nulos com posts antigos
    private Integer visualizacoes = 0;

    // Construtor Vazio (Obrigatório para o Hibernate)
    public Postagem() {
    }

    // Construtor Completo (Atualizado com as visualizações)
    public Postagem(Long id, String titulo, String conteudo, String autor, LocalDate data, Integer visualizacoes) {
        this.id = id;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor = autor;
        this.data = data;
        this.visualizacoes = visualizacoes;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    // Getters e Setters das visualizações (Atualizados para Integer)
    public Integer getVisualizacoes() { return visualizacoes; }
    public void setVisualizacoes(Integer visualizacoes) { this.visualizacoes = visualizacoes; }
}