package Assesment;
public class MinMaxArray{

    public static void main(String[] args) {
        int[] array = {12, 45, 7, 89, 34, 23, 67, 2, 50};
        int[] minMaxIndices = findMinMax(array);

        System.out.println("Minimum Value: " + array[minMaxIndices[0]] + " at index " + minMaxIndices[0]);
        System.out.println("Maximum Value: " + array[minMaxIndices[1]] + " at index " + minMaxIndices[1]);
    }

    public static int[] findMinMax(int[] array) {
        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[minIndex]) {
                minIndex = i;
            }
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }
        return new int[]{minIndex, maxIndex};
    }
}