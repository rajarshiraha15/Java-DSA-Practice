import java.util.Scanner;
public class Fahrenhite_to_Celcius {
  

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Fahrenhite : ");
        int F = sc.nextInt();

        int c = (F - 32) * 5 / 9;
        System.out.println(c);
    }
}
