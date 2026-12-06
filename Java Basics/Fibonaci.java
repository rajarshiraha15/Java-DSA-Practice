import java.util.Scanner;

public class Fibonaci {

    public static void fibonaci(int num) {
        int first_number = 0;
        int second_number = 1;
        int next_number;

      for (int i = 1; i <= num; i++) {
            System.out.print(first_number + " ");
            next_number = first_number + second_number;
            first_number = second_number;
           second_number = next_number;
    }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        fibonaci(num);

    }
}
