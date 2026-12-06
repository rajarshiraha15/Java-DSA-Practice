import java.util.Scanner;
public class CI{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int p = sc.nextInt();
        int r = sc.nextInt();
        int t = sc.nextInt();
         
        double amount = p * Math.pow((1+r/100),t);
        double ci = amount-p;
        System.out.print(amount);
        System.out.println();
       System.out.print(ci);
    }
}

    

