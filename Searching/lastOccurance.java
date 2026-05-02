import java.util.*;
public class lastOccurance {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);;
        int ele=sc.nextInt();
        System.out.println("Last Occurance index (rec soln)= "+lastOccuranceSorted(arr, 0, n-1, ele));
        System.out.println("Last Occurance index (iter soln)= "+iLastOccuranceSorted(arr,ele));

    }
    //returns the index of last occurance of an element in a sorted array 
    //recursive Solution
    public static int lastOccuranceSorted(int[] arr,int low,int high,int ele){
        int mid=(low+high)/2;
        if(low>high){
            return -1;
        }
        if(arr[mid]==ele){
            
            if(mid+1<arr.length && arr[mid+1]==ele){
                return lastOccuranceSorted(arr,mid+1,high,ele);
            }
            else{
                return mid;
            }
            
        }
        else if(arr[mid]>ele){
            return lastOccuranceSorted(arr, low, mid-1, ele);
        }
        else{
            return lastOccuranceSorted(arr, mid+1, high, ele);
        }
        
    }

    //Iterative Solution
    public static int iLastOccuranceSorted(int[] arr,int ele){
        int n=arr.length;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==ele){
                if(mid+1<n && arr[mid+1]==ele){
                    low=mid+1;
                }
                else{
                    return mid;
                }
            }
            else if(arr[mid]>ele){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return -1;
    }
}
