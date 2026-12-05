package com.vaibhav.array;

public class reverseArray {
    public static void main(String[] args) {
        int [] numbers = {12,43,56,75,87,98,44};
        int [] reverseArray = new int[numbers.length];
        int j=0;
        for (int i = numbers.length-1; i >=0 ; i--) {
            reverseArray[j] = numbers[i];
            j++;
        }
        for(int rev: reverseArray){
            System.out.println(rev);
        }
    }
}
