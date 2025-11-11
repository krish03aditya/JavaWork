package Assesment;

import java.util.Scanner;

public class ClassMonitor {
    public static int getNumberOfCuts(int n, int[] ranks) {
        int cuts = 0;
        int prevRank = n;

        for (int i = 0; i < ranks.length; i++) {
            if (ranks[i] < prevRank) {
                cuts += prevRank - ranks[i];
                prevRank = ranks[i];
            }
        }

        return cuts;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students in the class: ");
        int n = scanner.nextInt();

        System.out.print("Enter the number of ranks the HOD gets each time: ");
        int k = scanner.nextInt();

        int[] ranks = new int[k];

        for (int i = 0; i < k; i++) {
            System.out.print("Enter the rank of the " + (i + 1) + " student: ");
            ranks[i] = scanner.nextInt();
        }

        int cuts = getNumberOfCuts(n, ranks);

        System.out.println("The number of names cut in the list is: " + cuts);
    }
}