import java.util.Scanner;
public class Positive_Negetive_zero {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter the  number : ");
        int num = sc.nextInt();

        if(num>0){
            System.out.print("This number is a positive number ");
        }else if (num<0){
            System.out.print("This number is negetive number ");
        }else { 
            System.out.print("This number is zero ");
        }
    }
}
