import java.util.*;
public class tripletSum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int x=sc.nextInt();
        System.out.println("Triplet present with sum = "+findTripletSum(arr,x));
    }

    //searches for a triplet in sorted array whose sum is equal to x
    //in O(n^2)
    public static boolean findTripletSum(int[] arr,int x){
        int n=arr.length;
        int rem=0;
        for(int i=0;i<n-2;i++){
            rem=x-arr[i];
            int[] remarr=Arrays.copyOfRange(arr, i, n);
            if(twoPointerApproach.pairSum(remarr, rem)){
                return true;
            }
        }
        return false;
    }
    
}
