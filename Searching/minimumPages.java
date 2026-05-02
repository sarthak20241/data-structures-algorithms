import java.util.*;
public class minimumPages {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();

        System.out.println("allocate minimum pages = "+findMinimumPages(arr,k));
    }

    public static int findMinimumPages(int[] arr,int k){
        int high=0;
        int low=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            high+=arr[i];
            if(arr[i]>low){
                low=arr[i];
            }
        }
        int res=Integer.MAX_VALUE;
        while(low<=high){
            int mid=(low+high)/2;
            int kt=1;
            int s=0;
            // for(int i=0;i<arr.length;i++){
            //     if(arr[i]+s>mid){
            //         s=arr[i];
            //         kt++;
                    
            //     }
            //     else{
            //         s+=arr[i];
            //     }
            // }
            if(isFeasible(arr, k, mid)){
                res=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return res;
    }

    public static boolean isFeasible(int[] arr,int k, int ans){
        int req=1;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]+sum>ans){
                sum=arr[i];
                req++;
            }
            else{
                sum+=arr[i];

            }
        }
        System.out.println("ans = "+ans+" req = "+req);
        return (req<=k);
    }  

    
}
