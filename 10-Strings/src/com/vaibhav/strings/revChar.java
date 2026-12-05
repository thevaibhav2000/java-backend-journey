package com.vaibhav.strings;

import java.util.Scanner;

public class revChar {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.print("Enter the String : ");

        String Word = Sc.nextLine();

        for (int i = Word.length()-1; i >=0 ; i--) {
            System.out.print(Word.charAt(i));
        }
    }
}
