package com.vaibhav.patterns;

public class Decreasing_Star_Triangle {
    public static void main(String[] args) {
        int total_row = 5;
        for (int row = 1; row <=total_row ; row++) {

            for (int star = 1; star <=total_row-row+1; star++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
