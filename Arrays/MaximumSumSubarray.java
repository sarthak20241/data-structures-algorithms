import java.util.*;
public class MaximumSumSubarray {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(maximumSumSubarray(arr));
    }
    static int maximumSumSubarray(int[] arr){
        int max=arr[0];
        int sum=arr[0];
        for(int i=1;i<arr.length; i++){
            sum=(int)Math.max(sum+arr[i],arr[i]);
            max=(int)Math.max(sum,max);
            // if(arr[i]+sum<arr[i]){
            //     sum=arr[i];
            // }
            // else{
            //     sum+=arr[i];
            // }
            // if(sum>max){
            //     max=sum;
            // }
        }
        return max;
        // int sum=0;
        // int max=0;
        // if(checkNegative(arr)){
        //     int m=arr[0];
        //     for(int i=1;i<arr.length;i++){
        //         if(arr[i]>m){
        //             m=arr[i];
        //         }
        //     }
        //     return m;
        // }
        // for(int i=0; i<arr.length; i++){
        //     sum+=arr[i];
        //     if(sum>max){
        //         max=sum;
        //     }
        //     if(sum<0){
        //         sum=0;
        //     }
        // }
        // return max;
    }
    // static boolean checkNegative(int[] arr){
    //     for(int i=0; i<arr.length; i++){
    //         if(arr[i]>=0){
    //             return false;
    //         }
    //     }
    //     return true;
    // }
}
