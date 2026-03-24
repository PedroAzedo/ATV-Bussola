package com.ThiagoBussola.ATV1.book.Book;

public record DadosDetalhamentoBook(Long id, String nome, String autor) {
    public DadosDetalhamentoBook(Book book){
        this(book.getId(), book.getnome(), book.getautor());
    }

}
