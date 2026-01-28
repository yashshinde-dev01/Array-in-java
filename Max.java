public class Max {
    public static void main(String[] args) {
        int[]arr={1,2,3,44,5,6,7};
//        System.out.println(max(arr));
        int store=maxRange(arr,0,2);
        System.out.println(store);
    }
    static int maxRange(int[]arr,int start,int end){
        int maxVal=arr[start];
        for(int i=start;i<end;i++){
            if(arr[i]>maxVal){
                maxVal=arr[i];
            }
        }
        return maxVal;

//    static int max(int[]arr){
//        int maxVal=arr[0];
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]>maxVal){
//                maxVal=arr[i];
//            }
//        }
//        return maxVal;
    }
}
