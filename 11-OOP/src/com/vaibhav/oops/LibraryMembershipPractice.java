package com.vaibhav.oops;


class Library {
    String memberName;
    static int totalMembers = 0;

    static {
        System.out.println("Library System Initialized");
    }

    Library(String memberName) {
       this.memberName= memberName;
       totalMembers++;
    }

    static  void displayTotalMembers(){
        System.out.println("Total registered count is : "+ totalMembers);
    }
}
public class LibraryMembershipPractice {
    public static void main(String[] args) {
        Library l1 = new Library("Rahul");
        Library l2 = new Library("Priya");

        Library.displayTotalMembers();
    }
}
