package Lec3;

import java.util.Scanner;

public class ex4 {

    public static void main(String[] args) {
        int x, y;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number x: ");
        x = scanner.nextInt();
        System.out.print("Enter number y: ");
        y = scanner.nextInt();
        int z = (x + y) / 2;
        System.out.println("Average: " + z);
    }
}
