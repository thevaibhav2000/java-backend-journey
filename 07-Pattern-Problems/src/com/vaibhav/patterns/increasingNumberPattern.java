package com.vaibhav.patterns;

public class increasingNumberPattern {
    public static void main(String[] args) {
        int totalRow =5;
        for (int row = 1; row <=totalRow ; row++) {
            for (int num = 1; num <=row ; num++) {
                System.out.print(num);
            }
            System.out.println("");
        }
    }
}
