package com.vaibhav.strings;

public class vowelsCalculation {

    static int countVowels(String name) {
int count =0;
        for (int i = 0; i <name.length() ; i++) {
            if (name.charAt(i) == 'a'
                    || name.charAt(i) == 'A'
                    || name.charAt(i) == 'e'
                    || name.charAt(i) == 'E'
                    || name.charAt(i) == 'i'
                    || name.charAt(i) == 'I'
                    || name.charAt(i) == 'o'
                    || name.charAt(i) == 'O'
                    || name.charAt(i) == 'u'
                    || name.charAt(i) == 'U') {
                count++;
            }
        }
        return count;

    }

    public static void main(String[] args) {

        String name = "xyz";
        int count = countVowels(name);
        System.out.println(name);
        System.out.println("count of vowels is "+ count);
    }
}
