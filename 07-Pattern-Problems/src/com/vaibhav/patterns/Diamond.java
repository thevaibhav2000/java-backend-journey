package com.vaibhav.patterns;

public class Diamond {
    public static void main(String[] args) {
        int totalRow =5;
        for (int row = 1; row <=totalRow ; row++) {
            for (int space = 1; space <= totalRow - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row * 2 - 1; star++) {
                System.out.print("*");
            }
            System.out.println("");
        }

        for (int row = 1; row <=totalRow-1 ; row++) {
            for (int space = 1; space <= row - 1; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= 2 * ((totalRow-1) - row) + 1; star++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
