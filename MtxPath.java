package Classwork;

public class MtxPath {
    int c=0;
     static int numberOfPaths(int m, int n) {
        if (m == 1 || n == 1) {
            return 1;
        }
        System.out.println(m+","+n);
        return numberOfPaths(m - 1, n) + numberOfPaths(m, n - 1);
    }

    public static void main(String[] args) {

        System.out.println(numberOfPaths(5, 5));
    }
}