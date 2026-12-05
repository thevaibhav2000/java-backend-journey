package com.vaibhav.method;

public class calculateAverage {

    static double sumAverage(int a, int b, int c){

        double avg  = (double) (a+b+c)/3;
        return avg;
        
    }

    public static void main(String[] args) {
        System.out.println(sumAverage(13,67,23));
    }
}
