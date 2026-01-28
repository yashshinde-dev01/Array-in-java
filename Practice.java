import java.util.ArrayList;
import java.util.Arrays;

public class Practice {
    public static void main(String[] args) {
        int []arr1={1,3,4,7,10,12};
        int []arr2={2,3,6};
        double h=merge(arr1,arr2);
        System.out.println(h);
    }
//    int i=0;
//    int j=0;
//    ArrayList<Integer>lst=new ArrayList<>();
    static double merge(int[] arr1, int[] arr2){
        int i=0;
        int j=0;
        ArrayList<Integer>lst=new ArrayList<>();
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<=arr2[j]){
                lst.add(arr1[i]);
                i++;
            }else{
                lst.add(arr2[j]);
                j++;
            }
        }
        while(i<arr1.length){
            lst.add(arr1[i]);
            i++;
        }
        while(j<arr2.length){
            lst.add(arr2[j]);
            j++;
        }
        int n=lst.size();
        int mean=n/2;
        if(n %2!=0) {
            double val = lst.get(mean);
            return val;
        }else{
            double val2=(lst.get(mean)+lst.get(mean-1))/2;
            return val2;
        }

    }
}
