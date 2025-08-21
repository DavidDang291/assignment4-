package Assignment4;

import java.util.Scanner;

public class ex1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter x: ");
        int x = scanner.nextInt();
        if (x % 2 == 0) {
            System.out.print("-->X la so chan !!! ");
        } else {
            System.out.print("-->X la so le !!! ");
        }
    }
}