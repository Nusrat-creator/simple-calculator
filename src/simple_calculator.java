import java.util.Arrays;
import java.util.Scanner;

public class simple_calculator {
    private Scanner scanner;

    public simple_calculator(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        simple_calculator app = new simple_calculator(scanner);
        app.start();
    }

    public void start() {
        while (true) {
            displayMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number (1-7).");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();
            handleMenuChoice(choice);
        }
    }

    public void displayMenu() {
        System.out.println("Welcome to calculator choose your arithmatic!");
        System.out.println("1. Adding");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Power");
        System.out.println("6. Square root");
        System.out.println("7. Exit");
        System.out.print("Enter your choice(numbers): ");
    }

    public void handleMenuChoice(int choice) {
        switch (choice) {

            case 1:
                System.out.println("Adding numbers...");
                plus_operator adder = new plus_operator();
                double result = adder.add();
                System.out.println("Done! your result of adding numbers is %f".formatted(result));
                break;

            case 2:
                System.out.println("Subtracting numbers...");
                minus_operator subtractor = new minus_operator();
                double result_of_subtraction = subtractor.sub();
                System.out.println("Done! your result of subtracting numbers is %f".formatted(result_of_subtraction));
                break;

            case 3:
                System.out.println("Multiplying numbers...");
                multiplication_operator multiplicationOperator = new multiplication_operator();
                double reuslt_of_multiplication = multiplicationOperator.multiply();
                System.out.println("Done! your result of multiplying numbers is %f".formatted(reuslt_of_multiplication));
                break;

            case 4:
                System.out.println("Dividing number...");
                division_operator divisionOperator = new division_operator();
                double result_of_dividing = divisionOperator.divide();
                System.out.println("Done! your result of dividing numbers is %f".formatted(result_of_dividing));
                break;

            case 5:
                System.out.println("Powering number...");
                pow_operator powOperator = new pow_operator();
                double result_of_powering = powOperator.pow();
                System.out.println("Done! your result of power numbers is %f".formatted(result_of_powering));
                break;

            case 6:
                System.out.println("Square rooting...");
                square_root_operator sqrt = new square_root_operator();
                double result_of_sqrt = sqrt.square_root();
                System.out.println("Done! this is your answer %f".formatted(result_of_sqrt));
                break;

            case 7:
                System.out.println("Exiting...");
                scanner.close();
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice, try 1-7.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Please enter a whole number.");
            scanner.nextLine();
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            }
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
    }

    public class plus_operator {
        public double add() {
            int n_add = readInt("Please enter that how many numbers will you add: ");
            if (n_add <= 0) return 0;

            double[] numbers = new double[n_add];
            double sum = 0;

            for (int i = 0; i < numbers.length; i++) {
                double num = readDouble("Please, enter the %dth number: ".formatted(i + 1));
                numbers[i] = num;
                sum += numbers[i];
            }
            return sum;
        }
    }

    public class minus_operator {
        public double sub() {
            int n_sub = readInt("Please, enter how many numbers will you subtract: ");
            if (n_sub <= 0) return 0;

            double[] numbers_to_subtract = new double[n_sub];

            for (int j = 0; j < numbers_to_subtract.length; j++) {
                double num_sub = readDouble("Please enter the %dth number: ".formatted(j + 1));
                numbers_to_subtract[j] = num_sub;
            }

            double subtraction = numbers_to_subtract[0];
            for (int j = 1; j < numbers_to_subtract.length; j++) {
                subtraction -= numbers_to_subtract[j];
            }
            return subtraction;
        }
    }

    public class multiplication_operator {
        public double multiply() {
            int n_mul = readInt("Please, enter how many numbers will you multiply: ");
            if (n_mul <= 0) return 0;

            double[] numbers_to_multiply = new double[n_mul];
            double multiplier = 1;

            for (int k = 0; k < numbers_to_multiply.length; k++) {
                double num_mul = readDouble("Please enter the %dth number: ".formatted(k + 1));
                numbers_to_multiply[k] = num_mul;
                multiplier *= numbers_to_multiply[k];
            }
            return multiplier;
        }
    }

    public class division_operator {
        public double divide() {
            int n_div = readInt("Please, enter how many numbers will you divide: ");
            if (n_div <= 0) return 0;

            double[] numbers_to_divide = new double[n_div];

            for (int m = 0; m < numbers_to_divide.length; m++) {
                double num_mul = readDouble("Please enter the %dth number: ".formatted(m + 1));
                numbers_to_divide[m] = num_mul;
            }

            double divider = numbers_to_divide[0];
            for (int m = 1; m < numbers_to_divide.length; m++) {
                if (numbers_to_divide[m] == 0) {
                    System.out.println("Cannot divide by zero.");
                    return Double.NaN;
                }
                divider /= numbers_to_divide[m];
            }
            return divider;
        }
    }

    public class pow_operator {
        public double pow() {
            double number_suppose_to_be_get_power_to = readDouble("Please, enter the number: ");
            int number_of_power = readInt("Enter the number of power: ");

            double base = 1.0;
            boolean is_negative = number_of_power < 0;

            if (is_negative) {
                number_of_power = -number_of_power;
            }

            while (number_of_power > 0) {
                base *= number_suppose_to_be_get_power_to;
                number_of_power--;
            }

            if (is_negative) {
                if (base == 0) {
                    System.out.println("Cannot raise 0 to a negative power.");
                    return Double.NaN;
                }
                return 1.0 / base;
            }

            return base;
        }
    }

    public class square_root_operator {
        public double square_root() {
            double number_that_suppose_to_find_the_square = readDouble("Please enter the number: ");
            int degree_of_radical = readInt("Please enter the degree of radical: ");

            if (degree_of_radical == 0) {
                System.out.println("Degree of radical cannot be zero.");
                return Double.NaN;
            }
            if (number_that_suppose_to_find_the_square < 0 && degree_of_radical % 2 == 0) {
                System.out.println("Cannot take an even root of a negative number.");
                return Double.NaN;
            }

            return Math.pow(number_that_suppose_to_find_the_square, 1.0 / degree_of_radical);
        }
    }
}