import java.util.Scanner;
public class InputUser {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Name:");
        String name = sc.nextLine();
        System.out.println("Welcome:"+name);
        System.out.print("Enter your age:");
        int age = sc.nextInt();
        System.out.print(age+" Thank you For give your age ");
    }
}
