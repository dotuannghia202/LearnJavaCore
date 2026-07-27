import datastructures.BubbleSortJos;

public class Main {
    public static void main(String[] args) {

        int[] arr = BubbleSortJos.inputArray();
        System.out.print("Array before sorting by Bubble Sort: ");
        BubbleSortJos.printArray(arr);
        BubbleSortJos.sort(arr);
        System.out.print("Array after sorting by Bubble Sort: ");
        BubbleSortJos.printArray(arr);
    }
}