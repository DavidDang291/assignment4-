package Assignment4;

import java.util.Scanner;

public class ex7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so nguyen thu nhat: ");
        int x = scanner.nextInt();
        System.out.print("Nhap so nguyen thu hai: ");
        int y = scanner.nextInt();
        System.out.print("Nhap so nguyen thu ba: ");
        int z = scanner.nextInt();
        if (y <= x && z <= x) {
            System.out.println("X la so lon nhat: " + x);
        } else if (x <= y && z <= y) {
            System.out.println("Y la so lon nhat: " + y);
        } else if (x <= z && y <= z) {
            System.out.println("Z la so lon nhat: " + z);
        }
    }
}
