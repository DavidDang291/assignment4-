package Lec3;

import java.util.Scanner;

public class ex5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a boolean value: ");
        boolean x = scanner.nextBoolean();
        if (x) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }
    }
}
