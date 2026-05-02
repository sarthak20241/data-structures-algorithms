import java.util.*;
public class HeapSort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        heapSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }

    public static void heapSort(int[] arr,int n){
        buildHeap(arr,n);
        for(int i=n-1;i>=1;i--){
            swap(arr,0,i);
            maxHeapify(arr,i,0);
        }
    }
    public static void buildHeap(int[] arr,int n){
        for(int i=(n-2)/2;i>=0;i--){
            maxHeapify(arr,n,i);
        }
    }
    public static void maxHeapify(int arr[],int n, int i){
        int largest =i, left =2*i+1;    
        int right= 2*i+2;
        if(left<n && arr[left]>arr[largest]){
            largest=left;
        }
        if(right<n && arr[right]>arr[largest]){
            largest=right;
        }
        if(largest!=i){
            swap(arr,largest,i);
            maxHeapify(arr, n, largest);
        }
    }

    public static void swap(int[] arr,int x,int y){
        int temp=arr[x];
        arr[x]=arr[y];
        arr[y]=temp;
        
        System.out.println("New array "+Arrays.toString(arr));
    }
}
