import java.util.Scanner;

public class RelationalOperator {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to driving license portal");
        System.out.print("Enter your age :");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("Your are eligible to drive  " );
        }
        else{
            System.out.println("Plz you can drive bicycle");
        }
    }
}
