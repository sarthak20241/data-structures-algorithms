import java.util.*;
public class unboundedBinarySearch {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ele=sc.nextInt();
        System.out.println("Unbounded Binary Search Index Found at = "+unBoundedBinarySearch(arr, ele));
    }
    // the input array is infinite sized but sorted (means u dont have access to n)
    //you need to find the position of element in log(Position) time
    public static int unBoundedBinarySearch(int[] arr,int ele){
        
        if(arr[0]==ele){
            return 0;
        }
        int i=1;
        while(arr[i]<ele){
            i=i*2;
        }
        if(arr[i]==ele){
            return i;
        }

        return BinarySearch.recBinSearch(arr, i/2+1,i, ele);
    }

}
