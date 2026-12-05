package com.vaibhav.patterns;

public class numberPyramid {
    public static void main(String[] args) {
        int totalRow =5;
        for (int row = 1; row <=totalRow ; row++) {
            for (int space = 1; space <=totalRow-row ; space++) {
                System.out.print(" ");
            }
            for (int num = 1; num <=2*row-1 ; num++) {
                System.out.print(num);
            }
            System.out.println("");
        }
    }
}
