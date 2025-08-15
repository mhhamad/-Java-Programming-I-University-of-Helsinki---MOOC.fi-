
import java.util.*;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author mahmoud
 */
public class BirdManager {

    Scanner scan;
    ArrayList<Bird> birds;

    public BirdManager(Scanner scan, ArrayList<Bird> birds) {
        this.scan = scan;
        this.birds = birds;
    }

    public void start() {
        while (true) {
            System.out.print("?");
            String input = scan.nextLine();
            switch (input) {
                case "Add":
                    addBird();
                    break;
                case "Observation":
                    ObserveBird();
                    break;
                case "One":
                    printOne();
                    break;
                case "All":
                    printAll();
                    break;
                case "Quit":
                    return;

            }

        }
    }

    private void printAll() {
        for (Bird bird : birds) {
            System.out.println(bird);
        }
    }

    private void printOne() {
        System.out.print("Bird? ");
        String s = scan.nextLine();
        Bird bird = findBirdByName(s);
        if (bird == null) {
            System.out.println("Not a bird!");
            return;
        } else {
            System.out.println(bird);
        }
    }

    private Bird findBirdByName(String name) {
        for (Bird bird : birds) {
            if (bird.getName().equals(name)) {
                return bird;
            }
        }
        return null;
    }

    private void ObserveBird() {
        System.out.print("Bird? ");
        String s = scan.nextLine();
        Bird bird = findBirdByName(s);
        if (bird == null) {
            System.out.println("Not a bird!");
            return;
        } else {
            bird.incObservations();
        }
    }

    private void addBird() {
        System.out.println("Name: ");
        String name = scan.nextLine();
        System.out.println("Name in Latin: ");
        String nameInLatin = scan.nextLine();
        birds.add(new Bird(name, nameInLatin));
    }

}
