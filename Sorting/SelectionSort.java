import java.util.*;

//less memory writes compared to other sorting algorithms
// Not stable sorting algorithm
//in place algorithm which means that it does not require any extra memory for sorting

public class SelectionSort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        selectionSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }

    public static void selectionSort(int[] arr,int n){

        for(int i=0;i<n-1;i++){
            int min=arr[i];
            int pos=i;
            
            for(int j=i+1;j<n;j++){
                if(min>arr[j]){
                    min=arr[j];
                    pos=j;
                    
                }
            }
            System.out.println("swapping "+arr[i]+" with "+arr[pos]);
            
            swap(arr,i,pos);
            

        }
    }
    public static void swap(int[] arr,int x,int y){
        int temp=arr[x];
        arr[x]=arr[y];
        arr[y]=temp;
        
        System.out.println("New array "+Arrays.toString(arr));
    }
}
