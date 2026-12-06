import java.util.Scanner;
public class Multiplication_Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write the number : ");
        int num = sc.nextInt();

        for (int i = 1 ; i<=10 ; i++){
            System.out.print(num +" x "+ i + " = " + (num*i));
            System.out.println();
        }
    }
}
