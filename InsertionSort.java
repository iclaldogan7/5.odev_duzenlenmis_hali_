import java.util.Random;

public class InsertionSort {

    public InsertionSort(int[] array) {
        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j -= 1;
            }
            array[j + 1] = key;
        }
    }
    static void printArray(int[] array) {
        int n = array.length;
        for (int i = 0; i < n; i++)
            System.out.print(array[i] + " ");

        System.out.println();
    }

    public static void main(String args[]) {
        Random rand = new Random();
        int[] array = new int[50];
        for (int i = 0; i < array.length; i++)
            array[i] = rand.nextInt(501);

        new InsertionSort(array);

        printArray(array);
    }
}
