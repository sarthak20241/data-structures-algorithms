import java.util.*;
public class PairSum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=sc.nextInt();
        System.out.println(pairSum(arr, sum));
    }
    public static boolean pairSum(int[] arr,int sum){
        HashSet<Integer> h=new HashSet<Integer>();
        for(int i=0;i<arr.length;i++){
            if(h.contains(sum-arr[i])){
                return true;
            }
            else{
                h.add(arr[i]);
            }
        }
        
        
        return false;
    }

}
