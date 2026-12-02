
import java.util.Scanner;

public class FirstWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            // * taking input
            String input = scanner.nextLine();

            // ! break loop if empty string
            if (input.equals("")) {
                break;
            }

            // * inputs in array
            String[] pieces = input.split(" ");

            // * printing
            System.out.println(pieces[0]);

        }

    }
}
