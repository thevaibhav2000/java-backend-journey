package com.vaibhav.strings;



public class reverseString {

    public static void main(String[] args) {

        String a  = "java";
        String reversed = "";
        for (int i = a.length()-1;i>=0 ; i--) {
            reversed = reversed + a.charAt(i);

        }
        System.out.println(reversed);
    }
}
