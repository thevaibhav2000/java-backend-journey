package com.vaibhav.array;

public class StudentMarksAnalyzer {

    static int calculateTotal(int[] marks) {
        int totalMarks = 0;

        for (int i = 0; i < marks.length; i++) {
            totalMarks += marks[i];
        }

        return totalMarks;
    }
    static double calculateAverage(int result, int numOfStudent ) {

        double average = (double)result/numOfStudent;
        return  average;


    }

    static int findHighestMark(int[] marks) {

        int highest = marks[0];

        for (int i = 1; i < marks.length; i++) {

            if (highest<marks[i]){

                highest = marks[i];
            }

        }

         return  highest;
    }
    static int searchMark(int[] marks, int target) {


        for (int i = 0; i <marks.length ; i++) {
            if(target == marks[i]){

                return i;
            }
        }
      return -1;

    }
    static int countOccurrences(int[] marks, int target) {
        int count = 0;
        for (int i = 0; i <marks.length ; i++) {
            if(target == marks[i]){
                count++;
            }
        }
        return  count;
    }

    public static void main(String[] args) {
        int [] marks = {72, 85, 61, 90, 85};
        int result = calculateTotal(marks);
        double average =  calculateAverage(result, marks.length);
        int highestMarks = findHighestMark(marks);
        int found = searchMark(marks, 85);
        int count = countOccurrences (marks,85);
        System.out.println("Total Marks is : " + result);
        System.out.println("Average  is : " + average);
        System.out.println("Highest marks is  : " + highestMarks);
        System.out.println("found at index   : " + found);
        System.out.println("target  appears " + count +" times");
    }
}
