import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class LogicalOperator {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to ticket discount calculator");
        System.out.print("please enter your age :");
        int age = sc.nextInt();
        System.out.print("Are you female? True/False:");
        boolean isFemale = sc.nextBoolean();
        if(age<5){
            System.out.print("You got 75% discount");
        }
        else if(age>60 && isFemale){
            System.out.println("You got 45% discount");
        }

        else if(isFemale){
            System.out.println("You got 50% discount");
        }

        else{
            System.out.println("You got no discount");
        }
    }
}
