
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PrintingAFile {

    public static void main(String[] args) {
        Scanner scan;
        try {
            scan = new Scanner(Paths.get("data.txt"));
            while (scan.hasNextLine()) {
                System.out.println(scan.nextLine());
            }}
            catch (IOException ex) {
            Logger.getLogger(PrintingAFile.class.getName()).log(Level.SEVERE, null, ex);
        }

        }
    }

