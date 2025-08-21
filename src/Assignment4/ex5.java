
package Assignment4;

import java.util.Scanner;

public class ex5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Thu: ");
        int x = scanner.nextInt();

        switch (x) {
            case 2:
                System.out.print("-> MONDAY ");
                break;
            case 3:
                System.out.print("-> TUESDAY ");
                break;
            case 4:
                System.out.print("-> WEDNESDAY ");
                break;
            case 5:
                System.out.print("-> THURSDAY ");
                break;
            case 6:
                System.out.print("-> FRIDAY ");
                break;
            case 7:
                System.out.print("-> SATURDAY ");
                break;
            case 1:
                System.out.print("-> SUNDAY ");
                break;
            default:
                System.out.print("-> FALSE !!! ");
        }
    }
}

