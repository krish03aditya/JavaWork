package Assesment;

public class MaxNumbers3 {

    public static void main(String[] args) {
        int num1 = 5, num2 = 9 , num3 = 3;
        int maxOfThree = getMaxOfThree(num1, num2, num3);
        System.out.println("The maximum of " + num1 + ", " + num2 + ", and " + num3 + " is " + maxOfThree);
    }
    public static int getMaxOfThree(int num1, int num2, int num3) {
        if (num1 > num2 && num1 > num3) {
            return num1;
        } else if (num2 > num1 && num2 > num3) {
            return num2;
        } else {
            return num3;
        }
    }
}
