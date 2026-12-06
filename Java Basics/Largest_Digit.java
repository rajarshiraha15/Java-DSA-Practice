import java.util.Scanner;

public class Largest_Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the range of number : ");
        int num = sc.nextInt();
        System.out.print("Enter the first number : ");
        int largest = sc.nextInt();

        for (int i = 2; i <= num; i++) {
            System.out.print("Enter the " + i + " number : ");
            int values = sc.nextInt();
            if (values > largest) {
                largest = values;
            }

        }
        System.err.print("The largest number is : " + largest);
    }
}
