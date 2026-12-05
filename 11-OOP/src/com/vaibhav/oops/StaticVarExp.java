package com.vaibhav.oops;


class  Employees{

    String employeeName;
    double salary;
    static String companyName = "Microsoft";
}


public class StaticVarExp {
    public static void main(String[] args) {
        Employees e1 = new Employees();
        Employees e2 = new Employees();
e1.employeeName = "Rahul";
e1.salary = 20000;

        e2.employeeName = "Amit";
        e2.salary = 1000;
        Employees.companyName = "Google";
    }
}
