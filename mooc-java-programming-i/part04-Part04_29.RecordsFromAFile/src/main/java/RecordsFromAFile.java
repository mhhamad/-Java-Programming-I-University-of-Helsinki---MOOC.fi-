
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Name of the file:");
        String file = scanner.nextLine();
        try {
            // implement reading the file here.
            Scanner scan = new Scanner(Paths.get(file));
            while (scan.hasNextLine()) {
                String[] line = scan.nextLine().split(",");
                System.out.println(line[0]+", age: "+line[1]+ " years");
            }
        } catch (IOException ex) {
            System.out.println("Reading the file "+file +" failed.");
        }
    }
}
