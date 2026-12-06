import java.util.Scanner;
public class Sum_of_First_N_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int sum = 0 ;
        System.out.print("Enter how much numbers you want to put : ");
        int num = sc.nextInt();

        for(int i = 1 ; i<= num ; i++){
            System.out.print("Enter number " + i + " : ");
            sum +=sc.nextInt();

        }
        System.out.print("Result : " + sum);
    }
}
