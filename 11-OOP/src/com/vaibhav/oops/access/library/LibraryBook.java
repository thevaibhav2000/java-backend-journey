package com.vaibhav.oops.access.library;

public class LibraryBook {
    private String bookTitle;
    int shelfNumber;
    protected String libraryCode;
    public  String libraryName;

    public LibraryBook(String bookTitle, int shelfNumber,String libraryCode,String libraryName){
        this.bookTitle=bookTitle;
        this.shelfNumber=shelfNumber;
        this.libraryCode=libraryCode;
        this.libraryName = libraryName;
    }
}
