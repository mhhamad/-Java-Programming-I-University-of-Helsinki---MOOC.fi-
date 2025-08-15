
import java.util.ArrayList;
import java.util.Scanner;

public class mainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Bird> birds = new ArrayList<>();
        BirdManager birdmanager = new BirdManager(scanner, birds);
        birdmanager.start();
        // Write your program here -- consider breaking the program into 
        // multiple classes.
    }

}


