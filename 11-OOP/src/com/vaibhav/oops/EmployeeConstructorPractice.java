package com.vaibhav.oops;
class Employee {
    String name;
    int employeeId;
    double salary;


    Employee(String employeeName, int id, double employeeSalary) {
        name = employeeName;
        employeeId = id;
        salary = employeeSalary;

    }

    void displayDetails(){
        System.out.println(name+ " : " + employeeId+ " : " + salary);
    }
}

public class EmployeeConstructorPractice {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul",101,45000);
        Employee e2 = new Employee("Priya",102,60000);

        e1.displayDetails();
        e2.displayDetails();
    }
}
