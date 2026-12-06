import java.util.Scanner;
public class Aschii_Value {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter Character : ");
        char ch = sc.next().charAt(0);
       
        int aschii = (int) ch;


        System.out.print("The aschii Value is : " + aschii);
    }
}
