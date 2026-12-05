package com.vaibhav.patterns;

public class hollowRectangle {

    public static void main(String[] args) {
        int totalRow=5;
        for (int rows = 1; rows <=totalRow; rows++) {
            for (int col = 1; col<=totalRow ; col++) {
               if(rows==1 ||rows==totalRow|| col==1|| col == totalRow){
                   System.out.print("*");
               }
               else {
                   System.out.print(" ");
               }
            }

            System.out.println("");

            }
        }
    }

