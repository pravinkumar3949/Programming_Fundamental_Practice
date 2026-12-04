import java.util.Scanner;

public class IfElseCondition {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to examination grade");
        System.out.print("Plz enter your marks:");
        float marks = sc.nextFloat();
        if(marks<45){
            System.out.println("Failed");}
            else{
                System.out.println("Passed");
            }
        }
    }

