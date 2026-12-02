
/*

Program: java          Last Date of this Revision: December 02, 2026

Purpose: To generate 25 random numbers between 0 and 99 using an array and then displaying then as either odd or even.


Author: Matheson, 
School: CHHS
Course: Computer Programming 20
 

*/

package Mastery;

public class Exercise1 {
    public static void main(String[] args) {
        int[] numbers = new int[25];

        for (int i = 0; i < 25; i++) {
            numbers[i] = (int) (Math.random() * 100);
        }

        System.out.print("EVEN: ");
        for (int i = 0; i < 25; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.print(numbers[i] + " ");
            }
        }

        System.out.println(); 

        System.out.print("ODD: ");
        for (int i = 0; i < 25; i++) {
            if (numbers[i] % 2 != 0) {
                System.out.print(numbers[i] + " ");
            }
        }
    }
}
/*
 
EVEN: 12 8 2 26 90 68 86 56 50 56 84 82 
ODD: 83 79 77 71 57 7 31 63 87 27 59 85 51 

*/