import java.util.Scanner;

public class Rectangleinfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String answer;
        do {
            System.out.print("Enter the length of the rectangle: ");
            double length = scanner.nextDouble();
            System.out.print("Enter the width of the rectangle: ");
            double width = scanner.nextDouble();

            double area = length * width;
            double perimeter = 2 * (length + width);

            System.out.println("Area of the rectangle: " + area);
            System.out.println("Perimeter of the rectangle: " + perimeter);

            System.out.println("Do you want to calculate again? (yes/no)");
            answer = scanner.next();
            if (answer.equalsIgnoreCase("no")) {
                System.out.println("Exiting the program.");
                break;
            }
        } while (!answer.equalsIgnoreCase("no"));

        scanner.close();
    }
}
