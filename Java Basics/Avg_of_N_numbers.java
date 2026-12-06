import java.util.Scanner;
public class Avg_of_N_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how much numbers you want to put : ");
        int num = sc.nextInt();

        float sum = 0;
        for(int i = 1 ; i<=num ;i++){
        System.out.print("Enter number " + i + " :");
          sum += sc.nextInt();
        }
        System.out.print("The average of these numbers is : " +(sum/num));

    }
}
