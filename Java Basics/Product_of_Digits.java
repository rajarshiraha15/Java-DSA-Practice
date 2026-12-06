import java.util.Scanner;

public class Product_of_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the start number : ");
        int start_number = sc.nextInt();

        System.out.print("Enter the last number : ");
        int end_number = sc.nextInt();

        int mul = 1;
        for (int i = start_number; i <= end_number; i++) {
             mul = mul * i;
        }
        System.out.print("The sum of total number is : " + mul);
    }
}

