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
    private final List<Book> bookList;

    public BookService(HashMap<Long, Book> bookMap){
        this.bookMap = new HashMap<>();

        this.bookList = new ArrayList<>();

        for(Book book : bookList){
            bookMap.put(book.getId(), book);
        }
    }

    public List<Book> getBookList(){
        return this.bookList;
    }
    public Book getBook(Book book){
        for(Book b : bookList){
           if(b == book){
               return b;
           }
        }
        return null;
    }
    public Book getBookById(long id){
        for(Book b : bookList){
            if(b.getId() == id){
                return b;
            }
        }
        return null;
    }
    public Book addBook(Book book){
        book.setId(idk);
        bookMap.put(book.getId(), book);
        return book;
    }
    public Book deleteBook(Book book){
        bookMap.remove(book.getId());
        return book;
    }
    public Book deleteBookById(long id){
        bookMap.remove(id);
        return this.getBookById(id);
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
        b.setRead(isRead);
        return getBookById(id);
    }




}
