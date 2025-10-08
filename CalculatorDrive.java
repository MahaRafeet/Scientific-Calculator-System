import java.util.Scanner;

public class CalculatorDrive {
    public static Scanner scanner = new Scanner(System.in);
    public static ScientificCalculator calculator = new ScientificCalculator();

    public static void main(String[] args) {
        displayMenu();
    }

    public static void displayMenu() {
       Integer choice=0 ;
        while(choice!=13) {
            System.out.println("===== Scientific Calculator Menu =====");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Power");
            System.out.println("6. Square Root");
            System.out.println("6. sine");
            System.out.println("8. Cosine");
            System.out.println("9. Tangent");
            System.out.println("10. Logarithm (base 10)");
            System.out.println("11. Natural Log (ln)");
            System.out.println("12. Show Last Result");
            System.out.println("13. Exit");
            System.out.println("======================================");
            System.out.print("Please enter your choice:");
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1) {
                performAddition();
            } else if (choice == 2) {
                performSubtraction();
            } else if (choice == 3) {
                performMultiplication();
            } else if (choice == 4) {
                performDivision();
            } else if (choice == 5) {
                performPower();
            } else if (choice == 6) {
                performSquareRoot();
            } else if (choice == 7) {
                performSine();
            } else if (choice == 8) {
                performCosine();
            } else if (choice == 9) {
                performTangent();
            } else if (choice == 10) {
                performLogarithm();
            } else if (choice == 11) {
                performNaturalLog();
            } else if (choice == 12) {
                showLastResult();

            }
        }

            System.out.println("You Exit The Calculator Program ,GodBye!");

    }

    public static void performAddition() {
        System.out.print("Please Enter First value (Double) :");
        double a = scanner.nextDouble();
        System.out.print("Please Enter Second value (Double) :");
        double b = scanner.nextDouble();
        System.out.println("The result of Adding " + a + " to  " + b + " is : " + calculator.add(a, b));

    }

    public static void performSubtraction() {
        System.out.print("Please Enter First value (Double) :");
        double a = scanner.nextDouble();
        System.out.print("Please Enter Second value (Double) :");
        double b = scanner.nextDouble();
        System.out.println("The result of Subtracting " + b + " from  " + a + " is : " + calculator.subtract(a, b));

    }

    public static void performMultiplication() {
        System.out.print("Please Enter First value (Double) :");
        double a = scanner.nextDouble();
        System.out.print("Please Enter Second value (Double) :");
        double b = scanner.nextDouble();
        System.out.println("The result of Multiplying " + a + " by  " + b + " is : " + calculator.multiply(a, b));

    }

    public static void performDivision() {
        System.out.print("Please Enter First value (Double) :");
        double a = scanner.nextDouble();
        System.out.print("Please Enter Second value (Double) :");
        double b = scanner.nextDouble();
        System.out.println("The result of Dividing" + a + " by  " + b + " is : " + calculator.divide(a, b));

    }

    public static void performPower() {
        System.out.print("Please Enter Base value (Double) :");
        double a = scanner.nextDouble();
        System.out.print("Please Enter Exponent value (Double) :");
        double b = scanner.nextDouble();
        System.out.println("The result of " + a + " Power  " + b + " is : " + calculator.power(a, b));
    }

    public static void performSquareRoot() {
        System.out.print("Please Enter the value:");
        double value = scanner.nextDouble();
        System.out.println("The SquareRoot of " + value + " is : " + calculator.squareRoot(value));

    }

    public static void performSine() {
        System.out.print("Please Enter the angle In Degrees :");
        double degreesAngle = scanner.nextDouble();
        System.out.println("The sine of " + degreesAngle + " is : " + calculator.sine(degreesAngle));
    }

    public static void performCosine() {
        System.out.print("Please Enter the angle In Degrees :");
        double degreesAngle = scanner.nextDouble();
        System.out.println("The cosine of " + degreesAngle + " is : " + calculator.cosine(degreesAngle));

    }

    public static void performTangent() {
        System.out.print("Please Enter the angle In Degrees :");
        double degreesAngle = scanner.nextDouble();
        System.out.println("The Tangent of " + degreesAngle + " is : " + calculator.tangent(degreesAngle));

    }

    public static void performLogarithm() {
        System.out.print("Please Enter the value:");
        double value = scanner.nextDouble();
        System.out.println("The Logarithm of " + value + " is : " + calculator.logarithm(value));

    }

    public static void performNaturalLog() {
        System.out.print("Please Enter the value:");
        double value = scanner.nextDouble();
        System.out.println("The Natural log (Ln) of " + value + " is : " + calculator.naturalLog(value));

    }

    public static void showLastResult() {
        System.out.println("The last Result was :  " + calculator.getLastResult());
    }
}
