package prac;

import java.util.Scanner;

public class Voting {
    static void main() {


        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if (age < 18) {
            throw new RuntimeException("soory you cant vote!!!");
        } else {
            System.out.println("you can vote");

        }
    }
}