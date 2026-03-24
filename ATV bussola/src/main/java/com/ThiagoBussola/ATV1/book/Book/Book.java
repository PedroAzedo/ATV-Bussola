package com.ThiagoBussola.ATV1.book.Book;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "book")
@Entity (name = "Book")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String autor;
    private double preco;
    private String ISBN;

    private boolean ativo = true;

    public Book(DadosCadastroBook dados) {
        this.ativo = true;
        this.autor = dados.autor();
        this.ISBN = dados.ISBN();
        this.nome = dados.nome();
        this.preco = dados.preco();
    }


    public String getnome() {
        return nome;
    }

    public String getautor() {
        return autor;
    }

    public double getpreco() {
        return preco;
    }

    public Long getId() {
        return id;
    }

    public void atualizarInformacoes(@Valid DadosAtualizacaoBook dados) {
        if (dados.nome()!= null) {
            this.nome = dados.nome();
        }
         if (dados.autor()!=null) {
             this.autor = dados.autor();
         }
    }

    public void excluir() {
        this.ativo = false;
    }
}
