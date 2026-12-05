package com.vaibhav.strings;

import java.util.Scanner;

public class ReverseGString {

    static String reverseString(String text) {

        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {

            reversed = reversed + text.charAt(i);
        }

        return reversed;
    }
    static boolean isPalindrome(String word) {

        boolean isPalindrome = false;

        String reversed = reverseString(word);

        if (word.equals(reversed)) {
            isPalindrome = true;
        }

        return isPalindrome;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String : ");
        String word = sc.nextLine();

        String reversed = reverseString(word);
        boolean isPalindrome = isPalindrome(word);


        System.out.println(reversed);
        System.out.println(isPalindrome);
    }
}
