import java.util.Scanner;
public class Area_Of_Circle {
  public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);

    System.out.print("Enter the radius : ");
    float r = sc.nextInt();

    System.out.print("The area of circle is : " + (3.14*r*r));
  }    
}
