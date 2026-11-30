import java.util.Scanner;

public class calculator {

    static double division(Scanner input) {
        System.out.print("Enter 1st Number For Division: ");
        double n3 = input.nextDouble();
        System.out.print("Enter 2nd Number For Division: ");
        double n4 = input.nextDouble();

        if (n4 != 0) {
            return n3 / n4;
        } else {
            System.out.println("Error! Division by zero cannot be calculated!");
            return 0;
        }
    }

    static double squaring(Scanner input) {
        System.out.print("Give me a number to square: ");
        double no1 = input.nextDouble();
        return no1 * no1;
    }

    static double cubing(Scanner input) {
        System.out.print("Give me a number to cube: ");
        double no2 = input.nextDouble();
        return no2 * no2 * no2;
    }

    //----------------MAİN AREA------------------
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int select;

        System.out.println("Welcome to My Counter! Please Enter The Number for Calculation!");
        System.out.println("1-Addition\n2-Subtraction\n3-Multiplication\n4-Division\n5-Squaring\n6-Cubing");
        System.out.print("Your Choice: ");
        select = input.nextInt();

        switch (select) {
            case 1:
                System.out.print("Enter 1st Number: ");
                double a1 = input.nextDouble();
                System.out.print("Enter 2nd Number: ");
                double a2 = input.nextDouble();
                System.out.println("Addition Result: " + (a1 + a2));
                break;

            case 2:
                System.out.print("Enter 1st Number: ");
                double s1 = input.nextDouble();
                System.out.print("Enter 2nd Number: ");
                double s2 = input.nextDouble();
                System.out.println("Subtraction Result: " + (s1 - s2));
                break;

            case 3:
                System.out.print("Enter 1st Number: ");
                double m1 = input.nextDouble();
                System.out.print("Enter 2nd Number: ");
                double m2 = input.nextDouble();
                System.out.println("Multiplication Result: " + (m1 * m2));
                break;

            case 4:
                double divResult = division(input);
                if (divResult != 0) {
                    System.out.println("Division Result: " + divResult);
                }
                break;

            case 5:
                System.out.println("Squaring Result: " + squaring(input));
                break;

            case 6:
                System.out.println("Cubing Result: " + cubing(input));
                break;

            default:
                System.out.println("Geçersiz seçim!");
        }
    }
}
