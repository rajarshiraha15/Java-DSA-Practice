public class Swap_Two_num {
    public static void main(String[] args) {
        int a = 1;
        int b = 2;
        int temp;

        System.out.print("The first number is : " + a);
        System.out.println();
        System.out.print("The second number is : " + b);

        temp = a;
        a = b;
        b = temp;

        System.out.println();

        System.out.print("Now the first number is : " + a);
        System.out.println();
        System.out.print("Now the second number is : " + b);

    }

}
