package Assesment;

import java.util.Scanner;

public class ModifyString {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string:");
        String a = s.nextLine();

        System.out.println("Enter an index:");
        int i = s.nextInt();

        System.out.println("Enter a character:");
        char c = s.next().charAt(0);

        if (i < 0 || i >= a.length()) {
            System.out.println("Out of range");
        } else {
            StringBuilder stringBuilder = new StringBuilder(a);
            stringBuilder.setCharAt(i, c);
            String modified = stringBuilder.toString();
            System.out.println("Modified string: " + modified);
        }
    }
}