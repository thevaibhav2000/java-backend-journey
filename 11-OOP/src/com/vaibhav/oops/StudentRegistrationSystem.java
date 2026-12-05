package com.vaibhav.oops;

class Students{

    String studentName;
    int studentID;
    static int totalStudetns = 0;

    Students(String studentName,int studentID)
    {
        this.studentName = studentName;
        this.studentID =studentID;
        totalStudetns++;
    }
    void displayDetails(){
        System.out.println("Name of the Student  is : " + studentName + " and the Student ID is : "+ studentID);
    }
    static void displayTotalEmployees()
    {
        System.out.println("Total Count of Registered  Student is : "+  totalStudetns );
    }
}


public class StudentRegistrationSystem {
    public static void main(String[] args) {

        Students s1 = new Students("Rahul", 1012);
        Students s2 = new Students("Amit", 1013);
        Students s3 = new Students("Vaibhav", 1014);

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();

       Students.displayTotalEmployees();

    }
}
