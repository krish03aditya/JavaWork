package Classwork;

import java.util.*;
public class WeightedSubString {

    static int distinctSubString(String P, String Q, int K, int N){
        HashSet<String> S = new HashSet<String>();  // HashSet to store all the substrings
        for (int i = 0; i < N; ++i) {  // Iterate over all the characters in the string
            int sum = 0;  // Maintain the sum of all character weights encountered so far
            String s = "";  // Maintain the substring till the current position

            for (int j = i; j < N; ++j) {
                int pos = P.charAt(j) - 'a';  // Get the position of the character in the string Q
                sum += Q.charAt(pos) - '0';  // Add weight to the current value
                s += P.charAt(j);  // Add current character to the substring

                if (sum <= K) {  // If sum of character weights is <= K, then insert it into the set
                    S.add(s);
                } else {
                    break;  // If sum exceeds K, break the inner loop
                }
            }
        }
        return S.size();  // Return the required value
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input
        System.out.println("Enter the string P:");
        String P = scanner.nextLine();

        System.out.println("Enter the string Q:");
        String Q = scanner.nextLine();

        System.out.println("Enter the integer K:");
        int K = scanner.nextInt();

        int N = P.length();  // Length of the string P

        // Calling the function and printing the result
        int result = distinctSubString(P, Q, K, N);
        System.out.println("The number of distinct substrings with sum of character weights <= " + K + " is: " + result);
    }
}