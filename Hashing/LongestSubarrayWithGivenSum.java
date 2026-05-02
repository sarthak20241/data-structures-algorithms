import java.util.*;

public class LongestSubarrayWithGivenSum {
    public static void main(String[] args){
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=sc.nextInt();
        System.out.println(longestSubarrayWithGivenSum(arr, sum));
    }
    public static int longestSubarrayWithGivenSum(int[] arr, int sum){
        HashMap<Integer,Integer> m=new HashMap<Integer,Integer>();
        int presum=0;
        int max=0;
        for(int i=0;i<arr.length;i++){
            presum+=arr[i];
            if(m.containsKey(presum-sum)){
                max=Math.max(max,i-m.get(presum-sum));
            }
            if(presum==sum){
                max=i+1;
            }
            if(m.containsKey(presum)==false)
            {
                m.put(presum,i);
            }
        }
        return max;
    }
}


