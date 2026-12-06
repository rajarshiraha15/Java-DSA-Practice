import java.util.Scanner;
public class Square_And_Cube{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        System.out.print("Square of this number is : " + (num*num));
        System.out.println();
        System.out.print("Cube of this number is : " + (num*num*num));
    }
}