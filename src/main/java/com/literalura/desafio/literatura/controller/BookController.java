package com.literalura.desafio.literatura.controller;


import com.literalura.desafio.literatura.dto.BookDTO;
import com.literalura.desafio.literatura.model.Book;
import com.literalura.desafio.literatura.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping("/search")
    public BookDTO buscarYGuardar(@RequestParam String title) {
        Book libro = service.buscarYGuardarComoEntidad(title);
        return service.convertirADTO(libro);
    }

    @GetMapping
    public List<Book> listar() {
        return service.listarTodosConAutoresEIdiomas();
    }
}


