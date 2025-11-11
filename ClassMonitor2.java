package Assesment;

import java.util.Scanner;

public class ClassMonitor2 {
    public static int getNumberOfCuts(int n, int[] ranks) {
        int batchSize = ranks.length / n;
        int totalCuts = 0;

        for (int i = 0; i < n; i++) {
            int[] batchRanks = new int[batchSize];

            // Copy the ranks for the current batch into a new array
            for (int j = 0; j < batchSize; j++) {
                batchRanks[j] = ranks[i * batchSize + j];
            }

            // Calculate the number of cuts in the current batch
            int cuts = 0;
            int prevRank = n;

            for (int j = 0; j < batchRanks.length; j++) {
                if (batchRanks[j] < prevRank) {
                    cuts += prevRank - batchRanks[j];
                    prevRank = batchRanks[j];
                }
            }

            totalCuts += cuts;
        }

        return totalCuts;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students in the class: ");
        int n = scanner.nextInt();

        int[] ranks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter the rank for student " + (i + 1) + ": ");
            ranks[i] = scanner.nextInt();
        }

        int cuts = getNumberOfCuts(n, ranks);

        System.out.println("The number of names cut in the list is: " + cuts);
    }
}