
package com.vaibhav.oops;

class Course {

    String courseName;
    int courseFee;

    Course(String name) {
        this( name, 1000);
    }

    Course(String name, int fee) {
        courseName = name;
        courseFee= fee;
    }

    void displayDetails() {
        System.out.println(courseName + " : " + courseFee);
    }
}

public class CourseConstructorPractice {

    public static void main(String[] args) {

        Course c1 = new Course("java");


        Course c2 = new Course("Spring Boot",3000);

        c1.displayDetails();
        c2.displayDetails();
    }
}
