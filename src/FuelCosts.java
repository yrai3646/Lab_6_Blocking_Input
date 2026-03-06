import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double gallons = 0;
        double efficiency = 0;
        double price = 0;
        boolean validInput;
        do {
            validInput = false;
            System.out.print("Enter number of gallons in the tank: ");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                in.next();
            }
        } while (!validInput);


        do {
            validInput = false;
            System.out.print("Enter fuel efficiency (miles per gallon): ");
            if (in.hasNextDouble()) {
                efficiency = in.nextDouble();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                in.next();
            }
        } while (!validInput);


        do {
            validInput = false;
            System.out.print("Enter price of gas per gallon: ");
            if (in.hasNextDouble()) {
                price = in.nextDouble();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                in.next();
            }
        } while (!validInput);


        double costPer100 = (100 / efficiency) * price;
        double distance = gallons * efficiency;

        System.out.printf("Cost per 100 miles: $%.2f\n", costPer100);
        System.out.println("The car can go " + distance + " miles with a full tank.");
    }
}












