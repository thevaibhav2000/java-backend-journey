package com.vaibhav.array;

import java.util.Scanner;

public class searchElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int[] numbers = {10, 50, 30, 40, 50};
        int[] index = new int[numbers.length];
        int found = 0;
        System.out.print("Enter the number you want to search: ");
        int num = sc.nextInt();

        for (int i = 0; i < numbers.length; i++) {
            if (num == numbers[i]) {
                index[found] = i;
                found++;
            }

        }
        if (found > 0) {
            for (int i = 0; i < found; i++) {


                System.out.println("found at index " + index[i]);

            }
        } else {
            System.out.println(" not found");
        }
    }
}

// inorder to optimize space complexity
//int found = 0;
//
//for (int i = 0; i < numbers.length; i++) {
//        if (num == numbers[i]) {
//        System.out.println("Found at index " + i);
//found++;
//        }
//        }
//
//        if (found == 0) {
//        System.out.println("Not found");
//}