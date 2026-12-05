package com.vaibhav.strings;

public class count {

    public static void main(String[] args) {
        String text = "Java Backend Developer 123";

        int consonant = 0;
        int vowel = 0;

        for (int i = 0; i < text.length(); i++) {
              if((text.charAt(i)>= 'a' && text.charAt(i) <= 'z')||((text.charAt(i) >= 'A' && text.charAt(i) <= 'Z'))) {
                  if (text.charAt(i) == 'a'
                          || text.charAt(i) == 'A'
                          || text.charAt(i) == 'e'
                          || text.charAt(i) == 'E'
                          || text.charAt(i) == 'i'
                          || text.charAt(i) == 'I'
                          || text.charAt(i) == 'o'
                          || text.charAt(i) == 'O'
                          || text.charAt(i) == 'u'
                          || text.charAt(i) == 'U') {

                      vowel++;
                  } else {
                      consonant++;
                  }

              }
        }
        System.out.println(vowel);
        System.out.println(consonant);
    }
}
