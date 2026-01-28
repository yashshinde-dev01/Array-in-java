public class Scope {
    public static void main(String[] args) {
        // scope

        int a=10;
        int b=30;
        String name ="kunal";
        // block scope
        {
//           int a=89;// already intilisd outside the block u can not reintilised
            a=100; // u can modify original;
            System.out.println(a);//100
            int c=99;
            // vlaue intilised in this block,will remain in block
            name="ganesh";
            System.out.println("by inside"+name);
        }
        System.out.println("by outside"+name);


    }
//    static void random(int marks){
//     int num=67;
//        System.out.println(num);
//        System.out.println(marks);}
}
