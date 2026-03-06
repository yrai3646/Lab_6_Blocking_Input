import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random gen = new Random();

        int randomNumber = gen.nextInt(10) + 1;
        int userGuess = 0;
        boolean valid = false;


        do {
            System.out.print("Guess a number between 1 and 10: ");
            if (in.hasNextInt()) {
                userGuess = in.nextInt();
                if (userGuess >= 1 && userGuess <= 10) {
                    valid = true;
                } else {
                    System.out.println("Out of range! Please enter a number from 1 to 10.");
                }
            } else {
                String trash = in.next();
                System.out.println("Invalid input: " + trash + ". Please enter a whole number.");
            }
            in.nextLine();
        } while (!valid);


        System.out.println("The random number was: " + randomNumber);

        if (userGuess == randomNumber) {
            System.out.println("You got it! on the money!");
        } else if (userGuess < randomNumber) {
            System.out.println("Your guess was too low!");
        } else {
            System.out.println("Your guess was too high!");
        }
    }
}