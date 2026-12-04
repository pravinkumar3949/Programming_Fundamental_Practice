import java.util.Scanner;

public class Return {
    static void main() {
        greetingNumber();
        int first = readNumber();
        int second = readNumber();
        int sum = first+second;
        System.out.println("Sum of the number is :"+sum);

    }
    public static int readNumber(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Plz Enter the number:");
        int num = sc.nextInt();
        return num;
    }
    public static void greetingNumber(){
        System.out.println("Welcome to Calculation");
    }
}

