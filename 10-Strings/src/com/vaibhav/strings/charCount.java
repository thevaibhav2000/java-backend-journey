package com.vaibhav.strings;

import java.util.Scanner;

public class charCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter you String here :  ");
        String text = sc.nextLine();

        boolean[] visited = new boolean[text.length()];
        for (int i = 0; i <text.length() ; i++) {

            if(visited[i]){
                continue;
            }
            char current = text.charAt(i);
            int count = 0;
            for (int j = 0; j < text.length(); j++) {

                if (current == text.charAt(j)) {
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(current + " → " + count); }

        }
    }

