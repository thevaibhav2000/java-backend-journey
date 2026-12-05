package com.vaibhav.method;

public class complexMethod {
 static int square(int number){

     int sqr = number*number;
     return sqr;
 }
 static int addTen(int number){
     return number+10;
 }

    public static void main(String[] args) {

         int result = square (9);
      int finalResult =  addTen(result);

        System.out.println(result);
        System.out.println(finalResult);

    }
}
