import datastructures.InsertSortJos;

public class Main {
    public static void main(String[] args) {

        int[] arr = InsertSortJos.inputArray();
        System.out.print("Array before sorting by Select Sort: ");
        InsertSortJos.printArray(arr);
        InsertSortJos.sort(arr);
        System.out.println();
        System.out.print("Array after sorting by Select Sort: ");
        InsertSortJos.printArray(arr);
    }
}