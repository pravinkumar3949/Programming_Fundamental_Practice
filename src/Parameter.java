public class Parameter {
    static void main() {
        System.out.println("Sum of your number is :"+addTwoNum(3,4));
        System.out.println("Sum of your number is :"+addTwoNum(4,7));
        System.out.println("Sum of your number is :"+addTwoNum(6,8));
    }
    public static int addTwoNum(int firstNum , int secondNum){
        System.out.println("Fist  number is:"+firstNum);
        System.out.println("Fist  number is:"+secondNum);
        return firstNum+secondNum;// int sum = firstNum+secondNum
                                  // return sum;


    }
}
