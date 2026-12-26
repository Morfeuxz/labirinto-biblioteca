package br.com.morfeu.model;

import jakarta.persistence.*;

@Entity
public class Livro {
    @Id @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @Column (nullable = false)
    private String titulo;
    @Column(length = 13, nullable = false, unique = true)
    private String isbn;
    private Integer anoPublicacao;
    private String editora;
    private Integer quantidadeDisponivel;

    public Livro(String titulo, String isbn, Integer anoPublicacao, String editora, Integer quantidadeDisponivel) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.editora = editora;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    protected Livro() {}
    public Long getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }
    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
    public String getEditora() {
        return editora;
    }
    public void setEditora(String editora) {
        this.editora = editora;
    }
    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }
}
