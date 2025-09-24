package org.book.store.controller;

import org.book.store.model.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {
    List<Book> books = new ArrayList<>();

    @GetMapping("/")
    public List<Book> getAllBooks(){
        books.add(new Book());
        return this.books;
    }
}
