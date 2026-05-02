import java.util.*;
public class MergeSort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        mergeSort(arr,0,n-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void mergeSort(int[] arr,int low, int high){
        if(low<high){
            int mid=low+(high-low)/2;
            mergeSort(arr,low,mid);
            mergeSort(arr,mid+1,high);
            merge(arr,low,mid,high);
        }
    }
    public static void merge(int[] arr,int low,int mid,int high){
        int n1=(mid-low)+1;
        int n2=(high-mid);
        int[] left=new int[n1];
        int[] right=new int[n2];
        //all elements from low to mid
        for(int i=0;i<n1;i++){
            left[i]=arr[low+i];
        }
        // all elements from mid+1 to high
        for(int i=0;i<n2;i++){
            right[i]=arr[mid+1+i];
        }

        int i=0;
        int j=0;
        int k=low;
        while(i<n1 && j<n2){
            if(left[i]<=right[j]){
                arr[k]=left[i];
                i++;
            }
            else{
                arr[k]=right[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            arr[k]=left[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k]=right[j];
            j++;
            k++;
        }
    }

}
