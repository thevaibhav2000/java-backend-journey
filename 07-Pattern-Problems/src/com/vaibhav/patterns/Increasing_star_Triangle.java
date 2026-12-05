package com.vaibhav.patterns;

public class Increasing_star_Triangle {
    public static void main(String[] args) {
        int total_row =5;
        for (int row = 0; row <=total_row ; row++) {
            // star since no space required
            for (int star = 0; star < row ; star++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
