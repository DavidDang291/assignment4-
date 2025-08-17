package Lec3;

import java.util.Scanner;

public class ex8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the words (enter stop to stop): ");
        while (true) {
            String x = sc.next();
            if (x.equalsIgnoreCase("stop")) {
                break;
            }
            System.out.println(x);
        }
    }
}
