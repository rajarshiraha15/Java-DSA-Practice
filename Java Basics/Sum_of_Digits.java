import java.util.Scanner;

public class Sum_of_Digits {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the start number : ");
        int start_number = sc.nextInt();

        System.out.print("Enter the last number : ");
        int end_number = sc.nextInt();

        int sum = 0;
        for (int i = start_number; i <= end_number; i++) {
            sum = sum + i;
        }
        System.out.print("The sum of total number is : " + sum);
    }
}