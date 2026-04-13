package com.just_jul.bookLibraryAPI;

public class Book {

    private long id =0;
    private String title;
    private String author;
    private String genre;
    private int year;
    private boolean read;

    public Book(String title, String author, String genre, int year, boolean read){
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
        this.read = false;
    }

    public long getId(){
        return this.id;
    }
    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getGenre() {
        return this.genre;
    }

    public int getYear() {
        return this.year;
    }

    public boolean isRead() {
        return this.read;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setRead(boolean read) {
        this.read = read;

    }

}
