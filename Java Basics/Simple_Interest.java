import java.util.Scanner;
public class Simple_Interest {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter Principal : ");
        int p = sc.nextInt();

        System.out.print("Enter Rate Of Interest : ");
        int r = sc.nextInt();

        System.out.print("Enter the Time : " );
        int t = sc.nextInt();

        int simple_interest = (p*r*t)/100;

        System.out.print("The simple interest is : " + simple_interest);

        
    }
}
