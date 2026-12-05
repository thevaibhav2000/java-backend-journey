package com.vaibhav.strings;

public class frequency {
    public static void main(String[] args) {
        String text = "banana is good for health ";
        boolean[] visited = new boolean[text.length()];

        for (int i = 0; i < text.length(); i++) {
            if ((text.charAt(i) >= 'a' && text.charAt(i) <= 'z') || ((text.charAt(i) >= 'A' && text.charAt(i) <= 'Z'))) {
                if (visited[i]) {
                    continue;
                }

                char current = text.charAt(i);
                int count = 0;

                for (int j = 0; j < text.length(); j++) {

                    if (current == text.charAt(j)) {
                        count++;

                        visited[j] = true;
                    }
                }

                System.out.println(current + " → " + count);
            }
        }
    }
}