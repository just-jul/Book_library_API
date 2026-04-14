package com.just_jul.bookLibraryAPI;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class BookService {

    private final HashMap<Long, Book> bookMap;
    private long id = 1;

    public BookService(){
        this.bookMap = new HashMap<>();
    }

    public List<Book> getBookList(){
        return new ArrayList<>(bookMap.values());
    }
    public Book getBook(Book book){
        for(Book b : bookMap.values()){
            if(b.equals(book)){
                return b;
            }
        }
        return null;
    }
    public Book getBookById(long id){
        return bookMap.get(id);
    }
    public Book addBook(Book book){
        book.setId(this.id++);
        bookMap.put(book.getId(), book);
        return book;
    }
    public void deleteBook(Book book){
        bookMap.remove(book.getId());
    }
    public void deleteBookById(long id){
        bookMap.remove(id);
    }

    public Book updateBook(Book newBook, Long id){
        Book existingBook = bookMap.get(id);
        if(existingBook == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        existingBook.setTitle(newBook.getTitle());
        existingBook.setAuthor(newBook.getAuthor());
        existingBook.setGenre(newBook.getGenre());
        existingBook.setYear(newBook.getYear());
        existingBook.setRead(newBook.isRead());


        return existingBook;
    }
    public Book markRead(long id, boolean isRead){
        Book b = bookMap.get(id);
        if(b == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        b.setRead(isRead);
        return getBookById(id);
    }




}
