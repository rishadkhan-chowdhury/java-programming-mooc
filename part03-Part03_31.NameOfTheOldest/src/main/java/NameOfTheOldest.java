
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ! benchmarks
        int oldest = 0;
        String name = "";
        while (true) {
            // * taking input
            String input = scanner.nextLine();

            // ! break if empty
            if (input.equals("")) {
                break;
            }

            // * string into array
            String[] pieces = input.split(",");

            // * getting age from array
            int age = Integer.valueOf(pieces[1]);
            if (age > oldest) {
                oldest = age;

                // * name for older guy
                name = pieces[0];
            }

        }
        System.out.println("Name of the oldest: " + name);

    }
}
