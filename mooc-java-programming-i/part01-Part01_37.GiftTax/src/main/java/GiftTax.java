
import java.util.Scanner;

public class GiftTax {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Value of the gift?");
        int gift = Integer.valueOf(scan.nextLine());
        if (gift < 5000) {
            System.out.println("No tax!");
        } else if (gift < 25000) {
            System.out.println("Tax: " + (100 + 0.08 * (gift - 5000)));
        } else if (gift < 55000) {
            System.out.println("Tax: " + (1700 + 0.1 * (gift - 25000)));
        } else if (gift < 200000) {
            System.out.println("Tax: " + (4700 + 0.12 * (gift - 55000)));
        } else if (gift < 1000000) {
            System.out.println("Tax: " + (22100 + 0.15 * (gift - 200000)));
        } else {
            System.out.println("Tax: " + (142100 + 0.17 * (gift - 1000000)));
        }
    }
}
