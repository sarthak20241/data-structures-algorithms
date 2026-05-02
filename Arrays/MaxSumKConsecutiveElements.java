import java.util.*;

// Sliding Window Technique

// To find the maximum sum subarray of length k in the array
public class MaxSumKConsecutiveElements{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //
        int k=sc.nextInt();
        MaxSumOfKConsecutiveElements(arr, n, k);
    }

    static void MaxSumOfKConsecutiveElements(int[] arr, int n, int k){
        int res=0;
        int curr=0;
        if(k<=n){
            
            for(int i=0;i<k;i++){
                res+=arr[i];
            }
            curr =res;
            for(int i=1;i<n-k;i++){
                curr=curr-arr[i-1]+arr[i+k-1];
                if(curr>res){
                    res=curr;
                }
            }
            System.out.println("Maximum Sum of "+k+" Consecutive Elements is = "+ res);

        }
        else{
            System.out.println("The number of consecutive elements is greater than the size of array");
        }
        //return 0;
    }
}