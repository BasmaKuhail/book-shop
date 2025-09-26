package org.book.store.service;

import org.book.store.model.Book;
import org.book.store.repos.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    public List<Book> getAllBooks(){
        List<Book> books = bookRepository.findAll();
        //this will be time-consuming i think it's not the best way to do it
        for(Book book: books){
            String authorName = bookRepository.getAuthorNameByBookId((int)book.getId());
            book.setAuthor(authorName);
        }
        return books;
    }

    public Book getBookById(int bookId) {
        // Fetch the book (without authorName)
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Fetch authorName and store it in the model
        String authorName = bookRepository.getAuthorNameByBookId(bookId);
        book.setAuthor(authorName);

        return book;
    }
}
