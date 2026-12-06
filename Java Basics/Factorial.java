import java.util.Scanner;

public class Factorial {

    public static void factorial(int num) {
        int fact = 1;

        if (num == 1 || num == 0) {
            System.out.print("Factorial of this number is : 1 ");
        }
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        System.out.print("The factorial of this number is : " + (fact));

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        factorial(num);

    }
}