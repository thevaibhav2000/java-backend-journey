package com.vaibhav.array;

import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int[] marks = new int[5];
        for (int i = 0; i < marks.length ; i++) {
            System.out.println("Enter the marks of "+ (i + 1)  +  "  student :" );
            marks[i] = sc.nextInt();
        }
        System.out.println("all marks");

         for(int mark:marks){
            System.out.println(mark);
        }


    }
}
