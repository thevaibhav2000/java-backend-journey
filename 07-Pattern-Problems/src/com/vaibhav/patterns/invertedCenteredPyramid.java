package com.vaibhav.patterns;

public class invertedCenteredPyramid {
    public static void main(String[] args) {
        int totalRow =5;
        for (int row = 1; row <=totalRow ; row++) {
            for (int space = 1; space <=row-1 ; space++) {
                System.out.print(" ");
            }
            for (int start = 0; start < 2*(totalRow-row)+1; start++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
