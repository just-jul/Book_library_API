package com.just_jul.bookLibraryAPI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    private BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    // get all books
    @GetMapping("/books")
    public ResponseEntity<List<Book>> getALlBooks(){
        // 200 OK code
        // return JSON array of books
        return ResponseEntity.ok(bookService.getBookList());
    }
    // adding a new book
    @PostMapping("/books")
    // 201 created code
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(book));
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBook(@PathVariable long id){
        // 200 OK code
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // update a single book
    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@RequestBody Book book, @PathVariable long id){
        // 200 OK code
        return ResponseEntity.ok(bookService.updateBook(book, id));
    }

    // delete book
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable long id){
        // 204 No Content code
        return ResponseEntity.noContent().build();
    }

    // mark book as read / unread
    @PatchMapping("/books/{id}/read") // patch because we're updating only the one variable
    public ResponseEntity<Book> setBookAsRead(@PathVariable long id, @RequestParam boolean isRead){
        // 200 OK code
        return ResponseEntity.ok(bookService.markRead(id, isRead));
    }




}
