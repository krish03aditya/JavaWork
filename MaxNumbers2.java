package Assesment;

public class MaxNumbers2 {

    public static void main(String[] args) {
        int num1 = 5, num2 = 9;
        int maxOfTwo = getMaxOfTwo(num1, num2);
        System.out.println("The maximum of " + num1 + " and " + num2 + " is " + maxOfTwo);
    }

    public static int getMaxOfTwo(int num1, int num2) {
        if (num1 > num2) {
            return num1;
        } else {
            return num2;
        }
    }
}
