package Assignment4;

import java.util.Scanner;

public class ex4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap x: ");
        int x = scanner.nextInt();
        System.out.print("Nhap y: ");
        int y = scanner.nextInt();
        System.out.print("Nhap toan tu(+,-,*,/): ");
        char op = scanner.next().charAt(0);
        switch (op) {
            case '+':
                System.out.println("x+y= " + (x + y));
                break;
            case '-':
                System.out.println("x-y= " + (x - y));
                break;
            case '*':
                System.out.println("x-y= " + (x * y));
                break;
            case '/':
                if (y == 0) {
                    System.out.println("Loi: khong the chia cho 0 !!!");
                } else {
                    System.out.println(x + "/" + y + "=" + ((double) x / y));
                }
                break;
        }
    }
}
