package com.vaibhav.oops.access.application;

import com.vaibhav.oops.access.library.LibraryBook;

public class LibraryExternalTest {
    public static void main(String[] args) {
        LibraryBook l1 = new LibraryBook("python",1002,"l003","priya library");
        System.out.println(l1.libraryName);
        //System.out.println(l1.libraryCode);
    }
}
