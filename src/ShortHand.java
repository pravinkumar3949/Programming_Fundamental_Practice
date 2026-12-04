import java.util.Scanner;
public class ShortHand {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to smart calculation:");
        System.out.print("Enter your first number :");
        int a = sc.nextInt();
        int b = 10;
        b +=a;// or b = b+a
        System.out.println("Your smart lucky no:"+b);

       // same as -= ,*= , /= ,%=

    }
}
