
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // TODO
        int oldest = 0;
        while (true) {
            // * taking input
            String input = scanner.nextLine();

            // ! break if no input
            if (input.equals("")) {
                break;
            }

            // * string to array
            String[] pieces = input.split(",");

            // * storing input age
            int age = Integer.valueOf(pieces[1]);

            // * checking age
            if (age > oldest) {
                oldest = age;
            }

        }
        System.out.println("Age of the oldest: " + oldest);
    }
}
