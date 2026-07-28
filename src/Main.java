import datastructures.SelectSortJos;

public class Main {
    public static void main(String[] args) {

        int[] arr = SelectSortJos.inputArray();
        System.out.print("Array before sorting by Select Sort: ");
        SelectSortJos.printArray(arr);
        SelectSortJos.sort(arr);
        System.out.println();
        System.out.print("Array after sorting by Select Sort: ");
        SelectSortJos.printArray(arr);
    }
}