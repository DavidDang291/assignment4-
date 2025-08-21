package Assignment4;

import java.util.Scanner;

public class ex9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so: ");
        int x = scanner.nextInt();
        int y = (x >= 0) ? x : -x;
        System.out.println("Gia tri tuyet doi cua x la: " + x);
    }
}
