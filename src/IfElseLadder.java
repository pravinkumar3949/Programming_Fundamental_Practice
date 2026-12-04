import java.util.Scanner;

public class IfElseLadder {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to examination grade");
        System.out.print("plz enter your marks :");
        float marks = sc.nextFloat();
        if(marks<45){
            System.out.println("Failed");
        }
        else if(marks>=45 && marks<75){
            System.out.println("Fassed");

        }
        else if(marks<= 75){
            System.out.println("very good marks");
        }
        else{
            System.out.println("Excellent");
        }

    }
}
