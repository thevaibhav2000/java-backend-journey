package com.vaibhav.patterns;

public class Right_Aligned_Increasing_Star_Triangle {
    public static void main(String[] args) {
        int totalRow=5;
        for (int row = 1; row <=totalRow ; row++) {
            for (int space = 1; space <totalRow-row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row ; star++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}