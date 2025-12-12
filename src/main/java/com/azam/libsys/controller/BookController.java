package com.azam.libsys.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.azam.libsys.dto.BookRequest;
import com.azam.libsys.dto.BookResponse;
//import com.azam.libsys.entity.book;
import com.azam.libsys.service.BookService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) { this.bookService = bookService; }
    
    @GetMapping("/all")
    public List<BookResponse> getAllBooks() {
        return bookService.getAllBooks();
    }
    
    @PostMapping("/add")
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest request) {
    		BookResponse addBook = bookService.createBook(request);
        return ResponseEntity.ok(addBook);
	}
    
    @GetMapping("/available")
    public List<BookResponse> getBooksBystatus() {
    		return bookService.getAvailableBooks();
    }
    
     
    
}
