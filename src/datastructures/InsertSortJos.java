package datastructures;

import java.util.Scanner;

public class InsertSortJos {
    public InsertSortJos(){};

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

    public static int[] sort(int[] arr){
        for(int i = 1; i < arr.length; i++){
            int key = arr[i];
            int j = i;
            while(j - 1 >= 0 && arr[j-1] > key){
                arr[j] =  arr[j-1];
                j--;
            }
            arr[j] = key;
        }
        return arr;
    }
}
