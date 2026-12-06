   import java.util.Scanner;
   public class Product_of_first_N_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int product = 1 ;
        System.out.print("Enter how much numbers you want to put : ");
        int num = sc.nextInt();

        for(int i = 1 ; i<= num ; i++){
            System.out.print("Enter number " + i + " : ");
            product *=sc.nextInt();

        }
        System.out.print("Result : " + product);
    }
}

