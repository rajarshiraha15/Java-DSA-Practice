import java.util.Scanner;
public class Character_Is_Vowel_Or_Consonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter the character : ");
        char ch = sc.nextLine().charAt(0);

        if(ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u'||ch == 'A' ||ch == 'E'||ch == 'I'||ch == 'O'||ch == 'U' )
        {
            System.out.print("Character is vowel");
        }
        else
        {
            System.out.print("Character is consonant ");
        }
    }
}
