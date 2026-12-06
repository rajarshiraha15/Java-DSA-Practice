import java.util.Scanner;

public class Count_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the start number : ");
        int start_number = sc.nextInt();

        System.out.print("Enter the last number : ");
        int end_number = sc.nextInt();

        int count = 0;

        for (int i = start_number; i < end_number; i++) {

            count++;

        }
        System.out.print("Total " + count + " numbers are there ");
    }
}
