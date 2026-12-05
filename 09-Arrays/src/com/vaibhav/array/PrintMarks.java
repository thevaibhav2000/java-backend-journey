package com.vaibhav.array;

public class PrintMarks {



    public static void main(String[] args) {
        String[] names = {"Rahul", "Amit", "Priya", "Neha", "Vaibhav"};

        int[] marks ={72, 85, 61, 28, 99};
        int passCount =0;
        int failCount =0;
        int totalMarks = 0;
        int highestMarks = marks[0];
        String name = names[0];
        for (int i = 0; i < marks.length; i++) {
            totalMarks += marks[i];

            if(highestMarks< marks[i]){

                highestMarks = marks[i];
                name = names[i];
            }
            if(marks [i]>= 35) {
            passCount++;
                System.out.println("marks of  " + names[i] + " is " + marks[i] + " Pass");
            }else{
                failCount++;
                System.out.println("marks of  " + names[i] + " is " + marks[i] + " Fail");
            }
        }
        System.out.println("///////////////////////////////////////////////////////");
        System.out.println("Total Passed Students : "+ passCount);
        System.out.println("Total Failed Students : " + failCount);

        double average = (double) totalMarks / marks.length;
        System.out.println("Total Marks  is  : " + totalMarks);
        System.out.println("Average of " + marks.length+ " Student is  : " + average);


        System.out.println("Topper of class is  : " + name + " with marks " + highestMarks);


    }
}
