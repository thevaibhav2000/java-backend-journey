package com.vaibhav.array;

public class arraySum {
    public static void main(String[] args) {
        int[] numbers = {12, 45, 23, 98, 54, 76};
        int sum = 0;
        for (int a:numbers){
            sum = sum+a;        //sum

        }
        double  avg = (double) sum / numbers.length;   // average calculation.
        System.out.println("Avg of all numbers is :"+ avg );

    }
}