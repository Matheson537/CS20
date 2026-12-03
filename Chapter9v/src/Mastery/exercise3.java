
/*

Program: java          Last Date of this Revision: December 03, 2026

Purpose: To generate numbers between 0 and 9 500 times, use and array, loops, and counters to evaluate how many of each number was generated and then display all of this in columns. 

Author: Matheson, 
School: CHHS
Course: Computer Programming 20
 

*/



package Mastery;

public class exercise3 {

    public static void main(String[] args) {
        int[] numbers = new int[500];

        for (int i = 0; i < 500; i++) {
            numbers[i] = (int) (Math.random() * 10);
        }

        int count0 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 0) {
                count0++;
            }
        }

        int count1 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 1) {
                count1++;
            }
        }

        int count2 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 2) {
                count2++;
            }
        }

        
        
        int count3 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 3) {
                count3++;
            }
        }
        
        
        int count4 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 4) {
                count4++;
            }
        }

        int count5 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 5) {
                count5++;
            }
        }

        
        int count6 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 6) {
                count6++;
            }
        }
        
        
        
        int count7 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 7) {
                count7++;
            }
        }
        
        
        int count8 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 8) {
                count8++;
            }
        }

        int count9 = 0;
        for (int i = 0; i < 500; i++) {
            if (numbers[i] == 9) {
                count9++;
            }
        }
        System.out.printf("%-10s %s%n", "Numbers", "Occurrences");
        System.out.printf("%-10d %d%n", 0, count0);
        System.out.printf("%-10d %d%n", 1, count1);
        System.out.printf("%-10d %d%n", 2, count2);
        System.out.printf("%-10d %d%n", 3, count3);
        System.out.printf("%-10d %d%n", 4, count4);
        System.out.printf("%-10d %d%n", 5, count5);
        System.out.printf("%-10d %d%n", 6, count6);
        System.out.printf("%-10d %d%n", 7, count7);
        System.out.printf("%-10d %d%n", 8, count8);
        System.out.printf("%-10d %d%n", 9, count9);
        
    }
}

/*
 
  Numbers    Occurrences
0          61
1          51
2          42
3          54
4          53
5          47
6          43
7          59
8          46
9          44
 
 */
