package com.vaibhav.array;

public class minElement {
    public static void main(String[] args) {
        int[] numbers = {87, 45, 23, 98, 54, 76};
        int min = numbers[0];
        for (int i = 0; i < numbers.length ; i++) {
            if(min> numbers[i]){
                min = numbers[i];
            }

        }
        System.out.println("Minimum element in the array is :" + min);
    }
}
