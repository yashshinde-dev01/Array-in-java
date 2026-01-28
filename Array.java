import java.util.Arrays;
import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
//         array is store same data type uder single reference variable;
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];
//        arr[0] = 99;
//        arr[1] = 22;
//        arr[2] = 44;
//        arr[3] = 88;
//        System.out.println(arr[3]);// 88
//
//         input using for loop;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
//        for(int i=0;i<arr.length;i++){
//            System.out.println(arr[i] + " ");
//        }
//        //or
//       for (int num : arr) {// for every element of array ,print the element
//            System.out.print(num + " ");// here num represent element of array;
//        //or
        System.out.println(Arrays.toString(arr));
//         ex-2;
//        Scanner input=new Scanner(System.in);
//        String[] str=new String[5];
//        for(int i=0;i<str.length;i++){
//            str[i]=input.next();
//        }
//        System.out.print(Arrays.toString(str));

        }
    }

