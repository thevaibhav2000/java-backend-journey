package com.vaibhav.array;

public class compareArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] b = {1, 2, 3, 4, 99, 6, 7, 8, 9,98,87};
        boolean equal = true;
        if (a.length == b.length) {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    equal = false;
                    break;
                }

            }
            if (equal) {
                System.out.println(" equal");
            } else {
                System.out.println("not equal");
            }
        }else{
            System.out.println("array  are not equal ");
        }
    }
}

//boolean equal = true;
//
//if (a.length != b.length) {
//equal = false;
//        } else {
//        for (int i = 0; i < a.length; i++) {
//        if (a[i] != b[i]) {
//equal = false;
//        break;
//        }
//        }
//        }
//
//        if (equal) {
//        System.out.println("Equal");
//} else {
//        System.out.println("Not equal");
//}