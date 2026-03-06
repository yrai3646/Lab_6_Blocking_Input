import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double celsius = 0;
        boolean validInput = false;

        do {
            System.out.print("Enter temperature in Celsius: ");
            if (in.hasNextDouble()) {
                celsius = in.nextDouble();
                validInput = true;
            } else {
                String trash = in.nextLine(); // read bad input
                System.out.println("Invalid input: " + trash);
            }
        } while (!validInput);

        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

// Only print the Fahrenheit value (as required)
        System.out.printf("%.2f%n", fahrenheit);

        in.close();
    }
}

