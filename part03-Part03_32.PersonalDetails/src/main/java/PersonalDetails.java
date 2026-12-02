
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ! benchmarks
        int longestName = 0;
        String longestGuyName = "";
        double averageBirthYear = 0;
        int count = 0;

        while (true) {
            // * taking input
            String input = scanner.nextLine();

            // ! break if empty
            if (input.equals("")) {
                break;
            }

            // * string to array
            String[] pieces = input.split(",");

            // * finding longest name
            int length = pieces[0].length();
            if (length > longestName) {
                longestName = length;
                longestGuyName = pieces[0];
            }

            // * calculating average birth year
            double birthYear = Integer.valueOf(pieces[1]);
            averageBirthYear += birthYear;
            count++;

        }
        System.out.println("Longest name: " + longestGuyName);
        System.out.println("Average of the birth years: " + averageBirthYear / count);

    }
}
