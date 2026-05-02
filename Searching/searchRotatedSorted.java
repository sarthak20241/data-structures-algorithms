import java.util.*;
public class searchRotatedSorted {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ele=sc.nextInt();
        System.out.println("Index = "+searchInRotatedSortedArray(arr, n, ele));
    }
    public static int searchInRotatedSortedArray(int[] arr,int n, int ele){
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==ele){
                return mid;
            }
            //array is left sorted ...more sorted to the left of mid
            if(arr[low]<=arr[mid]){
                if(ele>=arr[low] && ele<arr[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            //array is right sorted
            else{
                if(ele<=arr[high] && ele>arr[mid]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return -1;
    }

}
