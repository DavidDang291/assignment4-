package ontap;
import java.util.Scanner;
public class scanner {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.print("Enter a double number: ");
        double number = scanner.nextDouble();
        System.out.println(number);
    }
}
