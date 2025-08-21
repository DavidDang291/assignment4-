package Assignment4;

import java.util.Scanner;

public class ex10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap do dai canh thu nhat: ");
        int x = scanner.nextInt();
        System.out.print("Nhap do dai canh thu hai: ");
        int y = scanner.nextInt();
        System.out.print("Nhap do dai canh thu ba: ");
        int z = scanner.nextInt();
        if (x + y > z && x + z > y && z + y > x) {
            System.out.println("La tam giac hop le !"); 
            if (x == y && y == z) {
            System.out.println("Day la mot tam giac deu !");
        } else if (x == y || y == z) {
            System.out.println("Day la mot tam giac can !");
        }
        } else {
            System.out.println("Cac canh tren khong the tao thanh tam giac !");
        }
    }

}
