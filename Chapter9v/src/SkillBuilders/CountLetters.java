package SkillBuilders;

import java.util.Scanner;

public class CountLetters {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[] alphabet = new char[26];
        for (int i = 0; i < alphabet.length; i++) {
            alphabet[i] = (char) ('A' + i);
        }

        System.out.print("Enter a phrase of your choice: ");
        String phrase = input.nextLine().toUpperCase();

        int letterCount = 0;

        for (int i = 0; i < phrase.length(); i++) {
            char currentChar = phrase.charAt(i);

            for (int j = 0; j < alphabet.length; j++) {
                if (currentChar == alphabet[j]) {
                    letterCount++;
                    break; 
                }
            }
        }

        System.out.println("Total letters: " + letterCount);
        input.close();
    }
}
