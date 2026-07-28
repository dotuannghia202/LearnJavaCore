package datastructures;

import java.util.Scanner;

public class BubbleSortJos {
    public BubbleSortJos(){};

    public static void printArray(int[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static int[] inputArray(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            System.out.print("Enter arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    public static void sort(int[] arr){
        for(int i = 0; i < arr.length; i++){
            boolean isSorted = true;
            for(int j = 0; j < arr.length - 1 - i; j++){
                if(arr[j] > arr[j+1]) {
                    isSorted = false;
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            if(isSorted) break;
        }
    }
}
