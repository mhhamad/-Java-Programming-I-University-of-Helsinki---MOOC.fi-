
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class StoringRecords {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Filename:");
        String file = scan.nextLine();

        ArrayList<Person> records = readRecordsFromFile(file);
        System.out.println("Persons: " + records.size());
        System.out.println("Persons:");
        for (Person person : records) {
            System.out.println(person);

        }
    }

    public static ArrayList<Person> readRecordsFromFile(String file) {
        ArrayList<Person> persons = new ArrayList<>();
        
        try {
            // implement reading the file here.
            Scanner scan = new Scanner(Paths.get(file));
            while (scan.hasNextLine()) {
                String[] line = scan.nextLine().split(",");
                persons.add(new Person(line[0],Integer.valueOf(line[1])));
            }
        } catch (IOException ex) {
            System.out.println("Reading the file "+file +" failed.");
        }
        // Write here the code for reading from file
        // and printing the read records
        return persons;

    }
}
