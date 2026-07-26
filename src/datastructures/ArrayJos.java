package datastructures;

public class ArrayJos {

    public ArrayJos(){};

    //Creat a static Array
    public static void printStaticArray(){
        int[] arr = {1, 2, 3};
        System.out.print("Static Array: ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    //Creat a dynamic Array
    public static void printDynamicArray(){
        int[] arr = new int[3];
        arr[0] = 4;
        arr[1] = 5;
        arr[2] = 6;
        System.out.println();
        System.out.print("Dynamic Array: ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
