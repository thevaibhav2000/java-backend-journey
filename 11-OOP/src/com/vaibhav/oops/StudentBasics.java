package com.vaibhav.oops;

class Student {

    String name;
    int marks;

}

public class StudentBasics {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        s1.name = "Vaibhav";
        s1.marks = 67;
        s2.name= "Amit";
        s2.marks =89;
        System.out.println("Name is " + s1.name +" and marks is "+ s1.marks);
        System.out.println("Name is " + s2.name +" and marks is "+ s2.marks);

        s1.marks = 99;
        System.out.println("Name is " + s1.name +" and marks is "+ s1.marks);
        System.out.println("Name is " + s2.name +" and marks is "+ s2.marks);

    }

}
