package com.vaibhav.oops;


class StudentRecord{
    String name;
    int marks;

    void displayDetails(){
        System.out.println("Name of the student is : "+name+  " and marks is : "+ marks);
    }
//    void updateMarks(){
//         marks += 10;
//    }
void increaseMarks(int amount) {
    marks += amount;
}

    int calculateBonusMarks() {
        return marks+15;
    }
    int calculateMarksWithBonus(int bonus) {
        // Write your logic
        return marks+bonus;
    }
}

public class StudentMethods {

    public static void main(String[] args) {

        StudentRecord s1 = new StudentRecord();
        StudentRecord s2 = new StudentRecord();
        StudentRecord s3 = new StudentRecord();
        StudentRecord s4= new StudentRecord();
        StudentRecord s5 = new StudentRecord();
        s1.name = "Rahul";
        s1.marks= 60;
        s2.name = " Amit";
        s2.marks = 70;
        s3.name = " Vaibhav";
        s3.marks = 75;

        s4.name = "Rahul";
        s4.marks=65;
        s5.name = "Priya";
        s5.marks=80;

        s1.displayDetails();
        s2.displayDetails();

        s1.increaseMarks(15);

        s2.increaseMarks(5);

        s1.displayDetails();
        s2.displayDetails();

        System.out.println("////////////////////////////////////");

        int result =  s3.calculateBonusMarks();

        System.out.println("Marks with bonus :" + result);
        System.out.println("Original Marks : "+ s3.marks);


        int result1 = s4.calculateMarksWithBonus(10);
        int result2 = s5.calculateMarksWithBonus(5);

        System.out.println(s4.name+ " Original Marks : " + s4.marks);
        System.out.println(s4.name+ " Marks with Bonus : " +result1);
        System.out.println(s5.name+ " Original Marks : " + s5.marks);
        System.out.println(s5.name+ " Marks with Bonus : " +result2);
    }
}
