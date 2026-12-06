    import java.util.Scanner;
public class Min_Of_Three_Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("enter the first number : ");
        int a = sc.nextInt();

        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        System.out.print("Enter the thired number : ");
        int c = sc.nextInt();

        if (a<b && a<c){
            System.out.print("The minimum number is : " + a );
        }else if (b<a && b<c){
            System.out.print("The minimum number is : " + b );
        }else { 
            System.out.print("The minimum number is " + c );
        }
    }
}

