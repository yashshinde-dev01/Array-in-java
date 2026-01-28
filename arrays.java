import java.util.Arrays;
import java.util.Scanner;
public class arrays {
    public static void main(String[] args) {
//        Scanner in=new Scanner(System.in);
//        String[] str=new String[5];
//        for(int i=0;i<str.length;i++){
//            str[i]=in.next();
//        }
//        System.out.println(Arrays.toString(str));
        int[] nums={1,2,3,4,5};
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void change(int[]arr){
        arr[0]=99;
    }
}
