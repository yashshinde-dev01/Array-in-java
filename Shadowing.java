//public class Shadowing {
//    static int x=89;// this will be shadowed at line 6
//    public static void main(String[] args) {
//        System.out.println(x);
//        int x;// class variable shodawed line 3 by this
//        x=57;
//        System.out.println(x);
//        fun();
//    }
//    static void  fun(){
//        System.out.println(x);
//    }
//}

//import java.util.Arrays;
//
// variable length arguments;
//public class Shadowing {
//    public static void main(String[] args) {
//        fun(1,3,54,7,8);
//        multiple(2,4,"yash","ram");
//    }
//    static void multiple(int a,int b,String...v){
//        System.out.println(Arrays.toString(v));
//    }
//    static void fun(int ...v){
//        System.out.println(Arrays.toString(v));
//
//    }
//}

// Overloading:// same function but differ in argument passing
//public class Shadowing{
//    public static void main(String[] args) {
//        fun(23);
//        fun("yash");
//    }
//    static void fun(int a){
//        System.out.println(a);
//    }
//    static void fun(String name){
//        System.out.println(name);
//    }
//}

// finding prime number
public class Shadowing{
    public static void main(String[] args) {
        System.out.println(isArmsstrong(153));

    }
    static boolean isArmsstrong(int n){
        int original=n;
        int sum=0;
        while(n>0){
            int rem=n%10;
            n=n/10;
            sum=sum+rem*rem*rem;
        }
        return sum==original;
    }
}
