package com.vaibhav.method;

public  class methodPractice{

      int  calculateSquare(int number){

        int square = number*number;
      return square;
    }

    public static void main(String[] args) {
        methodPractice mj = new methodPractice();
      int result = mj.calculateSquare(9) ;
        System.out.println(result);
    }
}