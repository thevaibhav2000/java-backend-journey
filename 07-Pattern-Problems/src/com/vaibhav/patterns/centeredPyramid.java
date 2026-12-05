package com.vaibhav.patterns;

public class centeredPyramid {
    public static void main(String[] args) {
        int totalRow =5;
        for (int row = 1; row <=totalRow ; row++) {
            for (int space = 1; space <totalRow-row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <=row*2-1 ; star++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
