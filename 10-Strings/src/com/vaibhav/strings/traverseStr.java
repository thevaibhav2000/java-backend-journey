package com.vaibhav.strings;

import java.util.Scanner;

public class traverseStr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String : ");
        String word = sc.nextLine();
        for (int i = 0; i <word.length() ; i++) {
            System.out.println(word.charAt(i));

        }
    }
}
