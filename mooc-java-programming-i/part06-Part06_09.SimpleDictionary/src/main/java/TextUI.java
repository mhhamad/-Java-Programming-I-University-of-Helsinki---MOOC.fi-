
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
public class TextUI {

    private Scanner scan;
    private SimpleDictionary dictionary;

    public TextUI(Scanner scan, SimpleDictionary dictionary) {
        this.scan = scan;
        this.dictionary = dictionary;
    }

    public void start() {
        while (true) {
            System.out.print("Command: ");
            System.out.flush();
            String command = scan.nextLine();
            if (command.equals("end")) {
                System.out.println("Bye bye!");
                break;
            } else if (command.equals("add")) {
                addTranslation();
            } else if (command.equals("search")) {
                translate();
            } else {
                System.out.println("Unknown command");
            }
        }
    }

    private void addTranslation() {
        System.out.print("Word: ");
        System.out.flush();
        String word = scan.nextLine();
        System.out.print("Translation: ");
        System.out.flush();
        String translation = scan.nextLine();
        dictionary.add(word, translation);
    }

    private void translate() {
        System.out.println("Word: ");
        System.out.flush();
        String word = scan.nextLine();
        if(dictionary.translate(word) == null){
            System.out.println("Word "+word+" was not found");
            return ;
        }
        System.out.println("Translation: "+dictionary.translate(word));
    }
}
