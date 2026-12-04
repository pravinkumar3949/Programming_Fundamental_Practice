import java.util.Scanner;

public class ArraySearching {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Array Searching");
        System.out.print("Plz Enter the you want to search:");
        int[] arr = {12, 23, 34, 34, 67, 88, 6, 8, 44, 66, 98, 99, 4};
        int num = sc.nextInt();
        boolean isMatch = isMatchNu(arr, num);
        if (isMatch) {
            System.out.println("Your number is match from system database");
        } else {
            System.out.println("Your number is not matched");
        }
    }

    public static boolean isMatchNu(int[] arr, int num) {
        int index = 0;
        while (index < arr.length) {
            if (num == arr[index]) {
                return true;
            }
            index++;
        }
        return false;
    }

}