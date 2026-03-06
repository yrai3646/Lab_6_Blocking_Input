import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double width = 0;
        double height = 0;
        boolean valid;


        do {
            valid = false;
            System.out.print("Enter the width of the rectangle: ");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                if (width > 0) {
                    valid = true;
                } else {
                    System.out.println("Width must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                in.next();
            }
        } while (!valid);


        do {
            valid = false;
            System.out.print("Enter the height of the rectangle: ");
            if (in.hasNextDouble()) {
                height = in.nextDouble();
                if (height > 0) {
                    valid = true;
                } else {
                    System.out.println("Height must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                in.next();
            }
        } while (!valid);


        double area = width * height;
        double perimeter = 2 * (width + height);
        double diagonal = Math.sqrt(Math.pow(width, 2) + Math.pow(height, 2));


        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
        System.out.printf("Diagonal length: %.2f\n", diagonal);
         /// close if
        ///close while
    }
}