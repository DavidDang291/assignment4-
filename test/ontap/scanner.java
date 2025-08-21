package Assignment4;

import java.util.Scanner;

public class ex11 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nhap a: ");
        int a = scanner.nextInt();
        System.out.print("Nhap b: ");
        int b = scanner.nextInt();
        System.out.print("Nhap c: ");
        int c = scanner.nextInt();

        if (a == 0) {
         
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Phuong trinh vo so nghiem !!!");
                } else {
                    System.out.println("Phuong trinh vo nghiem !!!");
                }
            } else {
                double x = -1.0 * c / b;
                System.out.println("Phuong trinh bac nhat, co 1 nghiem duy nhat: x = " + x);
            }
        } else {
          
            double delta = b * b - 4 * a * c;

            if (delta < 0) {
                System.out.println("Phuong trinh vo nghiem thuc.");
            } else if (delta == 0) {
                double x = -1.0 * b / (2 * a);
                System.out.println("Phuong trinh co nghiem kep: x1 = x2 = " + x);
            } else {
                double sqrtDelta = Math.sqrt(delta);
                double x1 = (-b + sqrtDelta) / (2 * a);
                double x2 = (-b - sqrtDelta) / (2 * a);
                System.out.println("Phuong trinh co 2 nghiem phan biet:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            }
        }

       
    }
}
