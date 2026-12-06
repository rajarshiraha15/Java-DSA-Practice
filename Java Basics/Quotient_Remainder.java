import java.util.Scanner;  
public class Quotient_Remainder {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter divinded : ");
        int div=sc.nextInt();

        System.out.print("Enter divisor : ");
        int divisor = sc.nextInt();

        int quotient = div / divisor;
        int  remainder = div % divisor;

        System.out.println(quotient);
        System.out.println(remainder);
    }
}


