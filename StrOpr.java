package Classwork;

import java.util.*;

public class StrOpr {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        scanner.close();

        int numPermutations = calculatePermutations(input);
        System.out.println("Number of permutations: " + numPermutations);
    }

    private static int calculatePermutations(String str) {
        HashMap<Character, Integer> charCountMap = new HashMap<>();
        for (char c : str.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Calculate the factorial of the length of the string
        int lengthFactorial = factorial(str.length());

        // Calculate the product of the factorials of the counts of each character
        int duplicateFactorialProduct = 1;
        for (int count : charCountMap.values()) {
            duplicateFactorialProduct *= factorial(count);
        }
        return lengthFactorial / duplicateFactorialProduct;
    }

    // Method to calculate the factorial of a number
    private static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}