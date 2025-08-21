package Assignment4;

import java.util.Scanner;

public class ex2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int x = scanner.nextInt();
        if (0 <= x && x <= 12) {
            System.out.println("--> Tre em");
        } else if (13 <= x && x <= 19) {
            System.out.println("--> Thieu nien");
        } else if (20 <= x && x <= 59) {
            System.out.println("--> Nguoi lon");
        } else if (x >= 60) {
            System.out.println("--> Nguoi cao tuoi");
        }
    }
}
