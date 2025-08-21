package Assignment4;

import java.util.Scanner;

public class ex6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap diem cua ban: ");
        double x = scanner.nextDouble();
        if (9 <= x && x <= 10) {
            System.out.print("Xuat sac ");
        } else if (8 <= x && x <= 8.9) {
            System.out.print("Tot ");
        } else if (6.5 <= x && x <= 7.9) {
            System.out.print("Kha ");
        } else if (5 <= x && x <= 6.4) {
            System.out.print("Trung binh ");
        } else if (x <= 5) {
            System.out.print("Khong dat ");
        }
    }
}
