import java.util.*;

public class SubarrayWithGivenSum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=sc.nextInt();
        FindSubarrayWithGivenSum(arr, n, sum);

    }
    static void FindSubarrayWithGivenSum(int[] arr,int n, int sum){
        int curr=arr[0];
        //start pointer
        int sptr=0;
        if(sum==curr){
            System.out.println("Yes");
        }
        else{
            int flag=0;
            //end pointer of sum sub array
            int eptr=1;
            while(eptr<n){
                if(curr>sum){
                    curr-=arr[sptr];
                    //changing the start pointer
                    sptr++;
                    //curr=0;
                }
                else if(curr==sum){
                    flag=1;
                    break;
                }
                else{
                    curr+=arr[eptr];
                    eptr++;
                }
                
                //System.out.println(curr);
            }
            if(flag==0){
                System.out.println("No");
            }
            else{
                System.out.println("Yes");
            }
        }
        
    }
    
}
