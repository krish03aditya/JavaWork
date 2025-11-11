package Classwork;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class NibbleShift {
    int x;

    int niblShft() {
       return (x & 0X0F) << 4 | (x & 0XF0) >> 4;
    }

    public static void main(String[] args) {
        int q;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number:");
        q = scanner.nextInt();

        NibbleShift obj = new NibbleShift();
        obj.x = q;
        int result = obj.niblShft();
        System.out.println("Result: " + result);
    }
}