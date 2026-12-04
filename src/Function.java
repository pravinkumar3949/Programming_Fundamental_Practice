public class Function {
    static void main() {
//        System.out.println(" in main method");
//        greeting();
//        System.out.println("Method calling complete");
//        greeting();
      firstPro();
//        System.out.println(" ");
     // secondPro();
//        System.out.println(" ");
//        thirdPro();

    }
     public static void firstPro(){
//         System.out.println("        *");
//         System.out.println("      * *");
//         System.out.println("    * * *");
//         System.out.println("  * * * *");
//         System.out.println("* * * * *");

         int rows = 0;
         while(rows<5){
             int space = 0;
             while(space<4-rows){
                 System.out.print("  ");
                 space++;
             }
             System.out.print("*");
             int i = 0;
             while(i<rows){
                 System.out.print(" *");
                 i++;
             }
             System.out.println();
             rows++;
         }
    }

    public  static void secondPro(){
        int rows = 0;
        while(rows<5){
            System.out.print("*");
            int i = 4;
            while(i>rows){
                System.out.print(" *");
                i--;
            }
            System.out.println();

            rows++;
        }
    }
    public static void thirdPro(){
       int rows = 0;
       while(rows<5){
           System.out.print("*");
           int i = 0;
           while(i<rows){
               System.out.print(" *");
               i++;
           }
        System.out.println();
           rows++;
       }
    }

    public static void greeting() {
        System.out.println("Good Morning");
    }
}
