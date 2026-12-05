package com.vaibhav.array;

public class swapArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5,7,8,98,67};
        int temp ;
        int left = 0;
        int right = a.length - 1;
        while (left < right) {
          temp= a[left];
          a[left]=a[right];
          a[right]=temp;

            left++;
            right--;

        }
        for (int array : a) {
            System.out.println(array);
        }
    }
}