package com.vaibhav.strings;

import java.util.Scanner;

public class evenChr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String which you want");
        String Word = sc.nextLine();
        System.out.println("Here is the even place character ");
        for (int i = 0; i <Word.length() ; i+=2) {

            System.out.println(Word.charAt(i));
        }
    }
    
}
