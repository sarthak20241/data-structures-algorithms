import java.util.*;

//stable sorting algorithm
//O(n^2) time complexity
public class BubbleSort{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        bubbleSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }
    
    public static void bubbleSort(int[] arr,int n){
       
        for(int i=0;i<n-1;i++){
             //optimization
            boolean swapped=false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    swap(arr,j,j+1);
                    //optimization
                    swapped=true;
                }
            }
            //if the arrays has no swaps in the current pass then break as it is now sorted no more passes required
            if(swapped==false){
                break;
            }
        }
        
    }

    public static void swap(int[] arr,int x,int y){
        arr[x]^=arr[y];
        arr[y]^=arr[x];
        arr[x]^=arr[y];
    }
}