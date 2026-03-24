package com.ThiagoBussola.ATV1.book.Controller;

import com.ThiagoBussola.ATV1.book.Book.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/dadosLivro")
public class bookController {

    @Autowired
    private BookRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroBook dados, UriComponentsBuilder uriBuilder){
        var book = new Book(dados);
        repository.save(book);

        var uri = uriBuilder.path("/books/{id}").buildAndExpand(book.getId()).toUri();

        return ResponseEntity.created(uri).body(new DadosDetalhamentoBook(book));
    }


    @GetMapping
    public ResponseEntity <Page<DadosListagemBook>> listar(Pageable paginacao){
        var page = repository.findAllByAtivoTrue(paginacao).map(DadosListagemBook::new);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    @Transactional
    public ResponseEntity atualizar(@RequestBody DadosAtualizacaoBook dados){
        var book = repository.getReferenceById(dados.id());
        book.atualizarInformacoes(dados);
        return ResponseEntity.ok(new DadosDetalhamentoBook(book));
    }
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir (@PathVariable Long id){
        var book = repository.getReferenceById(id);
        book.excluir();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar (@PathVariable Long id){
        var book = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosDetalhamentoBook(book));
    }

}