package com.vaibhav.oops.inheritance;


class Employee{
    private  String name;

    Employee(String name){
        this.name=name;
    }

    public String getName() {
        return name;
    }

    void work(){
        System.out.println("Employee is working");
    }
    static void companyPolicy(){
        System.out.println("General company policy");
    }
}


class  Developer extends  Employee{

    Developer(String name) {
        super(name);
    }
    @Override
    void work(){
        System.out.println("Developer is writing Java code");
    }
    static void companyPolicy(){
        System.out.println("Developer company policy");
    }
}
public class EmployeeInheritancePractice {
    public static void main(String[] args) {
        Employee e1 = new Developer("Rahul");
        Developer d1 = new Developer("Amit");
        System.out.println(e1.getName());
        e1.work();
        e1.companyPolicy();

        System.out.println(d1.getName());
        d1.work();
        d1.companyPolicy();
    }
}
