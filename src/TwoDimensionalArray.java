public class TwoDimensionalArray {
    static void main() {
//        int[][] arr = new int[2][3];
//        arr[0][0] = 9;
//        arr[0][1]= 10;
//        System.out.println(arr[0][ 1]);
//        System.out.println(arr.length);
        int[][] arr = {{2,3,4},{2,5,6}};
        // 2-D Traversal Array
        int i = 0;
        while(i<arr.length){
            int j =0;
            while(j<arr[i].length){
                System.out.print(arr[i][j]+" ");
                j++;
            }
            i++;
            System.out.println("");
        }
    }
}
