public class Array {
    static void main() {
//        int[] arr = new int[5];
//        arr[0]= 98;
//        arr[1]= 55;
//        arr[2]= 56;
//        arr[3]= 57;
//        arr[4]= 99;
        int[] arr = {98,55,56,57,99};
//        System.out.println(arr[0]);
//        System.out.println(arr[1]);
//        System.out.println(arr[2]);
//        System.out.println(arr[3]);
//        System.out.println(arr[4]);
        // Array Traversal
        int index = 0;
        while(index<arr.length){
            System.out.println(arr[index]);
            index++;
        }
        String[] stringArray = { "Hello","Hallow","Chalo","hoo"};
        System.out.println(stringArray[2]);
        System.out.println(stringArray.length);
    }
}
