package com.vaibhav.array;

public class maxElement {
    public static void main(String[] args) {
        int[] numbers = {12, 45, 23, 98, 54, 76};
          int max = numbers[0];
        for (int i = 1; i < numbers.length ; i++) {
           if (max< numbers[i]){
               max= numbers[i];
           }

        }
        System.out.println(" maximum element is :" + max);
    }
}
