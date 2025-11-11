package Assesment;

import java.util.Scanner;

public class MinMaxIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the element to search: ");
        int element = sc.nextInt();
        int minIndex = getMinIndex(arr);
        int maxIndex = getMaxIndex(arr);
        int elementIndex = getElementIndex(arr, element);
        System.out.println("Minimum value: " + arr[minIndex] + " at index " + minIndex);
        System.out.println("Maximum value: " + arr[maxIndex] + " at index " + maxIndex);
        if (elementIndex == -1) {
            System.out.println("Element not found in the array.");
        } else {
            System.out.println("Element " + element + " found at index " + elementIndex);
        }
    }

    private static int getMinIndex(int[] arr) {
        int minIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex;
    }

    private static int getMaxIndex(int[] arr) {
        int maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    private static int getElementIndex(int[] arr, int element) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                return i;
            }
        }
        return -1;
    }
}