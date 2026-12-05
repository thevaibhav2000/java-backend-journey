package com.vaibhav.loops;

import java.util.Scanner;

public class EmployeeBonusChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your's name : ");
        String employee = sc.nextLine();
        System.out.print("Enter your's Salary  : ");
        int salary = sc.nextInt();
        System.out.print("Enter your's Experience in year  : ");
        int experience = sc.nextInt();

       if(experience>=5 && salary < 50000){

           System.out.println(employee);
           System.out.println("eligible for bonus");
       } else if (experience>=5 && salary >= 50000) {
           System.out.println(employee);
           System.out.println("Not eligible — salary threshold");
           
       }else{
           System.out.println(employee);
           System.out.println("Not eligible — insufficient experience");
        }


    }
}
