package Lec4_ConditinalExression;

import java.util.Scanner;

public class exTF {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = 42;
        int y = 17;
        int z = 25;
        if (y < x && y <= z) {
            System.out.println("1. --> TRUE");
        } else {
            System.out.println("1. --> FALSE");
    
        }
        if (x%2 == y%2 || x%2 == z%2){
            System.out.println("2. --> TRUE");
        }else {
            System.out.println("2. --> FALSE");
    
        } if (x<=y+z && x>= y+z) {
            System.out.println("3. --> TRUE");
        } else {
            System.out.println("3. --> FALSE");
    
        }if (!(x<y && x<z)) {
            System.out.println("4. --> TRUE");
        } else {
            System.out.println("4. --> FALSE");
    
        }if ((x+y) %2 ==0 || !((z-y) %2 ==0)) {
            System.out.println("5. --> TRUE");
        } else {
            System.out.println("5. --> FALSE");
    
        }
    }
}
