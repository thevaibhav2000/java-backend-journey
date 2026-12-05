package com.vaibhav.array;

public class duplicatesElement {
    public static void main(String[] args) {

        int[] a = {34,54,33,88,54,21,76,33,88};
        int [] duplicates =new int[a.length];
        int duplicatesCount =0;
        for (int i = 0; i <a.length ; i++) {
            for (int j = i+1; j <a.length ; j++) {
                if(a[i]==a[j]){
                    boolean alreadyExists = false;
                    for (int k = 0; k <duplicatesCount ; k++) {
                       if(a[j]==duplicates[k]){
                           alreadyExists=true;
                           System.out.println("already exist");
                       }

                    }
                    if (!alreadyExists){
                        duplicates[duplicatesCount]=a[j];
                        duplicatesCount++;
                    }
                }

            }

        }

        for (int s = 0; s<duplicatesCount ; s++) {
            System.out.println(duplicates[s]);

        }
        }


   }
