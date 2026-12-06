import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number : ");
        int a = sc.nextInt();

        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        System.out.print("Choose operator (+,*,/,-) : ");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.print("The result is : " + (a + b));
                break;

            case '-':
                System.out.print("The result is : " + (a - b));

                break;

            case '*':
                System.out.print("The result is : " + (a * b));
                break;

            case '/':
                System.out.print("The result is : " + (a / b));
                break;

            default:
                System.out.print("You entered wrong command");
                break;
        }

    }
}
