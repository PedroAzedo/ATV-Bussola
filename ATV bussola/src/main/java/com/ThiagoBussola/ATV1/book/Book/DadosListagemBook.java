package com.ThiagoBussola.ATV1.book.Book;

public record DadosListagemBook(Long id, String nome, String autor, double preco) {

    public DadosListagemBook (Book book){
        this( book.getId(), book.getnome(), book.getautor(), book.getpreco());
    }
}
