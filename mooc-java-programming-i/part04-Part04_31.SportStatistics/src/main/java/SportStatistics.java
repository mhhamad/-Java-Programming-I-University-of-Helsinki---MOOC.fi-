
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("File:");
        String file = scan.nextLine();
        System.out.println("Team:");
        String team = scan.nextLine();

        try {
            Scanner scanf = new Scanner(Paths.get(file));
            int games = 0, wins = 0;
            while (scanf.hasNextLine()) {
                String[] line = scanf.nextLine().split(",");
                if (line[0].equals(team) || line[1].equals(team)) {
                    games++;
                    if (line[0].equals(team) && (Integer.valueOf(line[2]) > Integer.valueOf(line[3]))) {
                        wins++;
                    } else if (line[1].equals(team) && (Integer.valueOf(line[2]) < Integer.valueOf(line[3]))) {
                        wins++;
                    }
                }
            }
            System.out.println("Games: " + games);
            System.out.println("Wins: " + wins);
            System.out.println("Losses: " + (games - wins));

        } catch (Exception ex) {
            System.out.println("error");
        }
    }

}
