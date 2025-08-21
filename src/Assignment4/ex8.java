package Assignment4;

import java.util.Scanner;

public class ex8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap toa do x: ");
        double x = scanner.nextDouble();
        System.out.print("Nhap toa do y: ");
        double y = scanner.nextDouble();
        if (x > 0 && y > 0) {
            System.out.print("Goc phan tu 1 ");
        } else if (x < 0 && y > 0) {
            System.out.print("Goc phan tu 2 ");
        } else if (x < 0 && y < 0) {
            System.out.print("Goc phan tu 3 ");
        } else if (x > 0 && y < 0) {
            System.out.print("Goc phan tu 4 ");
        }
    }

}
