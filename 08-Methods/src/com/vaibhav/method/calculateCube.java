package com.vaibhav.method;

public class calculateCube {

    static int cube(int number){

        int result = number*number*number;
        return result;
    }

    public static void main(String[] args) {
      int cubeOfNumber =  cube(9);
        System.out.println(cubeOfNumber);
    }
}
