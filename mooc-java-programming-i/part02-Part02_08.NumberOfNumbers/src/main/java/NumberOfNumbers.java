
import java.util.Scanner;

public class NumberOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int v = 0;
        while (true) {
            System.out.println("Give a number:");
            if (scanner.nextLine().equals("0")) {
                break;
            }
            v++;
        }
        System.out.println("Number of numbers: " + v);
    }
}
