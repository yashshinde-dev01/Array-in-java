import java.util.Arrays;
import java.util.Scanner;
public class Twodarr {
    public static void main(String[] args) {
        // 2d array;
//         3 5 6
//         5 6 7
//         5 6 9
//        int[3][6]={
//            {1,2,3},//0th index
//            {4,5},//1st index
//            {6,7,8,9};//2nd index
//        }
        Scanner in=new Scanner(System.in);
        int[][]arr=new int[3][3];
//        System.out.println(arr.length);
        // input
        for(int row=0;row<arr.length;row++){
            //For each col in every row
            for(int col=0;col<arr[row].length;col++){
                arr[row][col]=in.nextInt();
            }
        }
        //output
//        for(int row=0;row<arr.length;row++){
//            //For each col in every row
//            for(int col=0;col<arr[row].length;col++){
//                System.out.print(arr[row][col]+" ");
//            }
//            System.out.println();
//        }
//         or output option-2
//        for(int row=0;row<arr.length;row++){
//            System.out.println(Arrays.toString(arr[row]));
//        }
        // or output option-3 called inhansed for loop;
        for(int[] a:arr){
            System.out.println(Arrays.toString(a));
        }


    }
}
