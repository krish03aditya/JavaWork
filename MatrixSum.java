package Assesment;

import java.util.Scanner;

public class MatrixSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking the number of rows and columns as input
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int cols = scanner.nextInt();

        int[][] matrix1 = new int[rows][cols];
        int[][] matrix2 = new int[rows][cols];
        int[][] sumMatrix = new int[rows][cols];

        // Input for the first matrix
        System.out.println("Enter the elements of the first matrix:");
        int sum1 = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix1[i][j] = scanner.nextInt();
                sum1 += matrix1[i][j];
            }
        }

        // Input for the second matrix
        System.out.println("Enter the elements of the second matrix:");
        int sum2 = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix2[i][j] = scanner.nextInt();
                sum2 += matrix2[i][j];
            }
        }

        // Calculating the sum of the two matrices
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sumMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }

        // Printing the sum of the two matrices
        System.out.println("Sum of the two matrices is:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(sumMatrix[i][j] + " ");
            }
            System.out.println();
        }

        // Printing the sum of the elements in each individual matrix
        System.out.println("Sum of elements in the first matrix: " + sum1);
        System.out.println("Sum of elements in the second matrix: " + sum2);

        scanner.close();
    }
}