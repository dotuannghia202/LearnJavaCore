package datastructures;

import java.util.Scanner;

public class StringJos {

    public StringJos(){

    }

    //String in Java is immutable, so we often use StringBuilder
    public void printStringBuilder(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the string: ");
        StringBuilder stringBuilder = new StringBuilder(scanner.nextLine());
        System.out.print("String you entered: ");
        System.out.println(stringBuilder.toString());
    }
}
