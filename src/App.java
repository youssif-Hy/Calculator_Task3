
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        Calculator calculator = new Calculator();
        while (true) {
            try {
                
            
            System.out.print("Enter  your Expression: ");
            String expression = input.nextLine();
            int fristNumber =0, secondNumber=0;
            char operator = ' ';
            for(char ch : expression.toCharArray()){
                if(ch == '+' || ch == '-' || ch == '*' || ch == '/'){
                    operator = ch;
                    break;
                }
            }
            String [] parts = expression.split("\\" + operator);
            fristNumber = Integer.parseInt(parts[0].trim());
            secondNumber = Integer.parseInt(parts[1].trim());
            calculator.fristNumber = fristNumber;
            calculator.secondNumber = secondNumber;
            calculator.operator = operator;
            } catch (Exception e) {
                System.out.println("Invalid expression. Please enter a valid expression (e.g., 3 + 4).");
                continue;
            }
            int result = calculator.getResult();
            System.out.println("Result: " + result);
            System.out.println("1. Continue");
            System.out.println("2. Exit");
            System.out.println("Choose an option: ");
            int choice = ValidOption(input.next(), 1, 2);
            if (choice == 2) {
                System.out.println("Exiting the calculator. Goodbye!");
                break;
            }


        }
    }
     public static int ValidOption(String option, int min, int max) {
        int optionInt = 0;
        while (true) {

            try {
                optionInt = Integer.parseInt(option);
                if (optionInt >= min && optionInt <= max) {
                    return optionInt;
                } else {
                    System.out.println("Invalid option. Please select a valid option between " + min + " and " + max + ".");
                    System.out.print("Please select an option: ");
                    option = new java.util.Scanner(System.in).nextLine();
                }

            } catch (NumberFormatException e) {
                System.out.println( "Invalid input. Please enter a number.");
                System.out.print("Please select an option: ");
                option = new java.util.Scanner(System.in).nextLine();
            }
        }
    }
}
