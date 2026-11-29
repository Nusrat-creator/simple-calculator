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
                System.out.println("Please enter a number (1-6).");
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
        System.out.println("4. Power");
        System.out.println("5. Square root");
        System.out.println("6. Exit");
        System.out.print("Enter your choice(numbers): ");
    }
    
    public void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.println("Adding numbers...");
                plus_operator adder = new plus_operator();
                double result = adder.add();
                System.out.print("Done! your result of adding numbers is %f".formatted(result));
                break;
            case 2:
                System.out.println("Subtracting numbers...");
                minus_operator subtractor = new minus_operator();
                double result_of_subtraction = subtractor.sub();
                System.out.print("Done! your result of subtracting numbers is %f".formatted(result_of_subtraction));
                break;
            case 3:
                System.out.println("Multiplying numbers...");
                multiplication_operator multiplicationOperator = new multiplication_operator();
                double reuslt_of_multiplication = multiplicationOperator.multiply();
                System.out.print("Done! your result of multiplying numbers is %f".formatted(reuslt_of_multiplication));
                break;
            case 4:
                System.out.println("Dividing number...");
                division_operator divisionOperator = new division_operator();
                double result_of_dividing = divisionOperator.divide();
                System.out.print("Done! your result of dividing numbers is %f".formatted(result_of_dividing));
                break;
            case 5:
                System.out.println("Managing Staff...");
             //   manageStaff();
                break;
            case 6:
                System.out.println("Exiting...");
                scanner.close();
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice, try 1-6.");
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

    public class plus_operator{
        public double add(){
            System.out.print("Please enter that how many numbers will you add:");
            int n_add = scanner.nextInt();
            scanner.nextLine().trim();
            double[] numbers = new double[n_add];
            int sum = 0;
            for(int i = 0;i< numbers.length;i++){
                System.out.print("Please,enter the %dth number:".formatted(i));
                double num = scanner.nextDouble();
                scanner.nextLine().trim();
                numbers[i] = num;
                sum+=numbers[i];
            }
            return sum;
        }
    }

    public class minus_operator{
        public double sub(){
            System.out.print("Please, enter how many numbers will you subtract:");
            int n_sub = scanner.nextInt();
            scanner.nextLine().trim();
            double[] numbers_to_subtract = new double[n_sub];
            int subtraction = 0;
            for (int j = 0;j<numbers_to_subtract.length;j++){
                System.out.print("Please enter the %dth number :".formatted(j));
                double num_sub = scanner.nextDouble();
                scanner.nextLine().trim();
                numbers_to_subtract[j] = num_sub;
                subtraction-=numbers_to_subtract[j];
            }
            return subtraction;
        }
    }

    public class multiplication_operator{
        public double multiply(){
            System.out.print("Please, enter how many numbers will you multiply:");
            int n_mul = scanner.nextInt();
            scanner.nextLine().trim();
            double[] numbers_to_multiply = new double[n_mul];
            int multiplier = 1;
            for (int k = 0;k<numbers_to_multiply.length;k++){
                System.out.print("Please enter the %dth number :".formatted(k));
                double num_mul = scanner.nextDouble();
                scanner.nextLine().trim();
                numbers_to_multiply[k] = num_mul;
                multiplier*=numbers_to_multiply[k];
            }
            return multiplier;
        }
    }

    public class division_operator{
        public double divide(){
            System.out.print("Please, enter how many numbers will you divide:");
            int n_div = scanner.nextInt();
            scanner.nextLine().trim();
            double[] numbers_to_divide = new double[n_div];
            int divider = 1;
            for (int m = 0;m<numbers_to_divide.length;m++){
                System.out.print("Please enter the %dth number :".formatted(m));
                double num_mul = scanner.nextDouble();
                scanner.nextLine().trim();
                numbers_to_divide[m] = n_div;
                divider*=numbers_to_divide[m];
            }
            return divider;
        }
    }
}
