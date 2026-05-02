import java.util.*;

public class BinarySearch{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        //input sorted array
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //if someone inputs not sorted array
        Arrays.sort(arr);
        int ele=sc.nextInt();

        int ind=binSearch(arr,n,ele);
        int ind2=recBinSearch(arr, 0, n-1, ele);
        System.out.println("Index = "+ind);
        System.out.println("Index from recursion = "+ind2);
    }

    //loop solution
    public static int binSearch(int[] arr,int n, int ele){
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==ele){
                return mid;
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

    //recursive solution to binary search
    public static int recBinSearch(int[] arr,int low,int high,int ele){
        int mid=(low+high)/2;
        if(low>high){
            return -1;
        }
        else if(arr[mid]==ele){
            return mid;
        }
        else if(arr[mid]>ele){
            return recBinSearch(arr,low,mid-1,ele);
        }
        else{
            return recBinSearch(arr, mid+1, high, ele);
        }
        
    }
}