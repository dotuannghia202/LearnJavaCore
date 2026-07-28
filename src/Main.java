import datastructures.BubbleSortJos;

public class Main {
    public static void main(String[] args) {

        int[] arr = BubbleSortJos.inputArray();
        System.out.print("Array before sorting by Insert Sort: ");
        BubbleSortJos.printArray(arr);
        BubbleSortJos.sort(arr);
        System.out.println();
        System.out.print("Array after sorting by Insert Sort: ");
        BubbleSortJos.printArray(arr);
    }
}