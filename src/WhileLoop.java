import java.util.Scanner;

public class WhileLoop {
    static void main() {
//        int i = 1;// initialization
//        while (i<=10)// condition
//        {
//            System.out.println(i);// actual work
//            i++;// i = i+1 // i += 1 // updating number
//        }
//
        Scanner sc = new Scanner(System.in);
        int i = 1;
        while(i<=5){
            System.out.print("Plz Enter the number:");
            int input = sc.nextInt();
            System.out.println(input);
            i++;

        }


    }
}
