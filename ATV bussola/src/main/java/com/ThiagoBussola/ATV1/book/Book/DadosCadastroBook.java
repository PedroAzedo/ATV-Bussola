package com.ThiagoBussola.ATV1.book.Book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroBook(


        @NotBlank
        String nome,

        @NotBlank
        String autor,

        @NotNull
        double preco,

        @NotBlank
        String ISBN) {
}
