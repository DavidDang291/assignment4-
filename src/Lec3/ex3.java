
package Lec3;

import java.util.Scanner;
public class ex3 {
    public static void main(String[] args) {
        short x;
        short y;
        Scanner scanner= new Scanner(System.in);
        System.out.print("enter x: ");
         x= scanner .nextShort();
        System.out.print("enter y: ");
         y= scanner .nextShort();
           int sum= x+y;
         System.out.println("sum: "+sum);
    }
    
}
