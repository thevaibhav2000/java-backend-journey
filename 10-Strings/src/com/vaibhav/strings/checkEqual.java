package com.vaibhav.strings;

public class checkEqual {
    public static void main(String[] args) {
        String a = "Java";
        String b = new String("Java");
        String c =b;
        System.out.println("======================================================================");
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(b == c);
        System.out.println(b.equals(c));
    }
}
