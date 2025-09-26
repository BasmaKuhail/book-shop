package org.book.store.controller;

import jakarta.persistence.Access;
import org.book.store.model.Book;
import org.book.store.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    BookService bookService;

//    public BookController(BookService bookService){
//        this.bookService = bookService;
//    }
    //view all books
    @GetMapping("/")
    public ResponseEntity viwAllBooks(){
        return new ResponseEntity(bookService.getAllBooks(), HttpStatus.OK);
    }

    @GetMapping("/getbook/{id}")
    public ResponseEntity getBookById(@PathVariable int id){
        return new ResponseEntity(bookService.getBookById(id), HttpStatus.OK);
    }
}
