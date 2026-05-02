import java.util.*;
public class SubarrayWithGivenSum {
    public static void main(String[] args){
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=sc.nextInt();
        System.out.println(subarrayWithGivenSum(arr, sum));
    }
    public static boolean subarrayWithGivenSum(int[] arr, int sum){
        HashSet<Integer> set=new HashSet<Integer>();
        int presum=0;
        for(int i=0;i<arr.length;i++){
            presum+=arr[i];
            if(set.contains(presum-sum)){
                return true;
            }
            if(presum==sum){
                return true;
            }
            set.add(presum);
        }
        return false;
    }
}
