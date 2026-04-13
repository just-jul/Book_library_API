package com.just_jul.bookLibraryAPI;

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
        // return JSON array of books
        return ResponseEntity.ok(bookService.getBookList());
    }
    // adding a new book
    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        return ResponseEntity.created(null).body(bookService.addBook(book));
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBook(@PathVariable long id){
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // update a single book
    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@RequestBody Book book, @PathVariable long id){
        return ResponseEntity.ok(bookService.updateBook(book, id));
    }

    // delete book
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable long id){
        return ResponseEntity.ok(bookService.deleteBookById(id));
    }

    // mark book as read / unread
    @PatchMapping("/books/{id}/read")
    public ResponseEntity<Book> setBookAsRead(@PathVariable long id, @RequestParam boolean isRead){
        return ResponseEntity.ok(bookService.markRead(id, isRead));
    }




}
