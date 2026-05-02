import java.util.*;
public class firstOccurance {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);;
        int ele=sc.nextInt();
        System.out.println("First Occurance index (rec soln)= "+firstOccuranceSorted(arr, 0, n-1, ele));
        System.out.println("First Occurance index (iter soln)= "+iFirstOccuranceSorted(arr,ele));

    }
    //returns the index of first occurance of an element in a sorted array 
    //recursive Solution
    public static int firstOccuranceSorted(int[] arr,int low,int high,int ele){
        int mid=(low+high)/2;
        if(low>high){
            return -1;
        }
        if(arr[mid]==ele){
            
            if(mid-1>=0 && arr[mid-1]==ele){
                return firstOccuranceSorted(arr,low,mid-1,ele);
            }
            else{
                return mid;
            }
            
        }
        else if(arr[mid]>ele){
            return firstOccuranceSorted(arr, low, mid-1, ele);
        }
        else{
            return firstOccuranceSorted(arr, mid+1, high, ele);
        }
        
    }

    //Iterative Solution
    public static int iFirstOccuranceSorted(int[] arr,int ele){
        int n=arr.length;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==ele){
                if(mid-1>=0 && arr[mid-1]==ele){
                    high=mid-1;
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
