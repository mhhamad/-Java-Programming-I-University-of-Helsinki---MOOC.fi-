
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int v = 0;
        while (true) {
            System.out.println("Give a number:");
            int x = Integer.valueOf(scanner.nextLine());
            if (x == 0) {
                break;
            }
            if (x < 0) {
                v++;
            }
        }
        System.out.println("Number of negative numbers: " + v);
    }
}
