
public class FromOneToParameter {

    public static void main(String[] args) {
        printUntilNumber(5);
    }

    public static void printUntilNumber(int x) {
        int i = 1;
        while (x-- > 0) {
            System.out.println(i++);
        }
    }
}
