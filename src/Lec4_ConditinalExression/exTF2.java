package Lec4_ConditinalExression;

import java.util.Scanner;

public class exTF2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What percentage did you earn?: ");
        int x = scanner.nextInt();
        if (x >= 90) {
            System.out.println("--> You got an A! ");
        }
        if (x >= 80) {
            System.out.println("--> You got an B! ");
        }
        if (x >= 70) {
            System.out.println("--> You got an C! ");
        }
        if (x >= 60) {
            System.out.println("--> You got an D! ");
        }
        if (x < 60) {
            System.out.println("--> You got an F! ");
        }
    }
}
