
import java.util.Scanner;

public class DivisibleByThree {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    }

    public static void divisibleByThreeInRange(int x, int y) {
        for (; x <= y; x++) {
            System.out.print((x%3==0 ? x+"\n" : ""));
        }
    }
}
