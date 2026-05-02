import java.util.*;
public class peakElement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Peak Element at index = "+findPeakElement(arr, n));
    }

    //finds any peak element in the array
    //peak element is element in the array which is greater than its previous and next element
    public static int findPeakElement(int[] arr,int n){
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if((mid==0 || arr[mid-1]<arr[mid])&& (mid==n-1 || arr[mid+1]<arr[mid])){
                return mid;
            }
            if(mid-1>=0 && arr[mid-1]>=arr[mid]){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return -1;
    }
}
