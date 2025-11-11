package Assesment;

import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class DuplicateFinder{

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            }
            set.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of integers: ");
        int n = scanner.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter integer " + (i+1) + ": ");
            nums[i] = scanner.nextInt();
        }
        boolean result = containsDuplicate(nums);
        System.out.println("Contains duplicate: " + result);
    }
}