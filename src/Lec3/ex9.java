package Lec3;

import java.util.Scanner;

public class ex9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int x = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter a sentence: ");
        String y = scanner.nextLine();
        System.out.println("Number: " + x);
        System.out.println("Sentence: " + y);
    }
}
