
package Assignment4;

import java.util.Scanner;

public class ex3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("- Nhap nam: ");
        int x = scanner.nextInt();
        if (x % 4 == 0 && x % 100 != 0) {
            System.out.print(x + "La Nam Nhuan !!! ");
        } else {
            System.out.print(x + " Khong Phai Nam Nhuan !!! ");
        }
    }
}