import java.util.Scanner;

public class Prime_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        int count = 0;

        if (num % num == 0) {
            count++;
            if (num % 1 == 0 && num % 2 != 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.print("This number is prime number ");
        } else {
            System.out.print("Its not a prime number ");
        }
    }
}
