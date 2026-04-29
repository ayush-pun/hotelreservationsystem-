package prac;

import java.util.Scanner;

public class Exception1 {
    static void main() {
        Scanner sr = new Scanner(System.in);

        int arr[] = new int[5];
        //nested try catch block

        try{
            System.out.println("i am the first try block");
            try{
                arr[6] = 10;
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
