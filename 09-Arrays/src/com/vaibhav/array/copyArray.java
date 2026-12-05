package com.vaibhav.array;

public class copyArray {

    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int [] b = new int[a.length];

        for (int i = 0; i <a.length ; i++) {
            b[i] =a[i];

        }
        for(int rev:a){
            System.out.println(rev);
        }
        b[0] =999;
        for(int rever:b){
            System.out.println(rever);

        }
    }
}
