package com.vaibhav.patterns;

public class Right_Aligned_Decreasing_Star_Triangle {
    public static void main(String[] args) {
        int totalRow =5;
          for (int row = 0; row<=totalRow ; row++) {
              //space
              for (int space = 1; space <=row -1 ; space++) {
                  System.out.print(" ");
              }
              //star
                  for (int start = 1; start <totalRow-row+1; start++) {
                      System.out.print("*");
                  }
                  //line change
              System.out.println(" ");
              }
        }
    }

