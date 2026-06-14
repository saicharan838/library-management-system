package com.sai.springboot.controllers;

import com.sai.springboot.dto.BookDto;
import com.sai.springboot.services.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;


    @PostMapping
    public ResponseEntity<BookDto> createBook(@Valid @RequestBody BookDto bookDto){
        BookDto savedBook = bookService.createBook(bookDto);
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<BookDto>> getBooks(){
        List<BookDto> books = bookService.getBooks();
        return ResponseEntity.ok(books);
    }


    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable("id") Long bookId){
        BookDto book = bookService.getBookById(bookId);
        return ResponseEntity.ok(book);
    }


    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBook(
            @PathVariable("id") Long book_id,
            @Valid @RequestBody BookDto book){

        BookDto updatedBook = bookService.updateBook(book_id, book);
        return ResponseEntity.ok(updatedBook);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable("id") Long book_id){
        bookService.deleteBook(book_id);
        return ResponseEntity.ok("Book is successfully deleted");
    }


    @PostMapping("/{book_id}/borrow/{user_id}")
    public ResponseEntity<BookDto> borrowBook(
            @PathVariable("book_id") Long book_id,
            @PathVariable("user_id") Long user_id){

        BookDto borrowedBook = bookService.borrowBook(book_id, user_id);

        if(borrowedBook != null){
            return ResponseEntity.ok(borrowedBook);
        }else{
            return ResponseEntity.badRequest().build();
        }
    }


    @PostMapping("/{book_id}/return")
    public ResponseEntity<BookDto> returnBook(
            @PathVariable("book_id") Long book_id){

        BookDto returnedBook = bookService.returnBook(book_id);

        if(returnedBook != null){
            return ResponseEntity.ok(returnedBook);
        }else{
            return ResponseEntity.badRequest().build();
        }
    }
}