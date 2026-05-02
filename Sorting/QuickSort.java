import java.util.*;

public class QuickSort{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        hquickSort(arr,0,n-1);
        System.out.println(Arrays.toString(arr));
        lquickSort(arr, 0, n-1);
        System.out.println(Arrays.toString(arr));
    }

    //quickSort Function for Houre's Partiton Function
    public static void hquickSort(int[] arr,int l,int h){
        if(l<h){
            int p=hPartition(arr,l,h);
            hquickSort(arr,l,p);
            hquickSort(arr,p+1,h);
        }
    }

    public static void lquickSort(int[] arr,int l,int h){
        if(l<h){
            int p=lPartition(arr,l,h);
            lquickSort(arr, l, p-1);
            lquickSort(arr, p+1, h);
        }
    }
    
    //Hoare's Partition Algorithm
    public static int hPartition(int[] arr,int l,int h){
        int i=l-1;
        int j=h+1;
        int pivot=arr[l];
        while(true){
            do{
                i++;
            }while(arr[i]<pivot);
            
            do{
                j--;
            }while(arr[j]>pivot);
            if(i>=j){
                return j;
            }
            swap(arr,i,j);
        }
    }

    //Lomuto's Partition Algorithm
    public static int lPartition(int[] arr,int l,int h){
        int i=l-1;
        
        int pivot=arr[h];
        for(int j=l;j<=h-1;j++){
            if(arr[j]<pivot){
                i++;
                swap(arr,i,j);
            }
        }
        swap(arr,i+1,h);    //swapping the pivot to its right position
        return i+1;
    }

    public static void swap(int[] arr,int x,int y){
        int temp=arr[x];
        arr[x]=arr[y];
        arr[y]=temp;
        
        System.out.println("New array "+Arrays.toString(arr));
    }
}