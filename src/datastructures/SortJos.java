package datastructures;

import java.util.Arrays;
import java.util.Scanner;

public class SortJos {
    public SortJos(){};

    public void sortArray(){
        int[] arr = new int[5];
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter number " + "arr[" +i+ "]: ");
            arr[i] = scanner.nextInt();
        }
        System.out.print("Array before sorting: ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        Arrays.sort(arr);
        System.out.println();
        System.out.print("Array after sorting: ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
