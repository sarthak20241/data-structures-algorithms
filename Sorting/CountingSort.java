import java.util.*;

public class CountingSort{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        
        countingSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }
    public static void countingSort(int[] arr,int n){
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
        }
        //range of elements in array for eg if array is[0, 3, 2 ,5, 5 , 8 , 2] here since elements are ranging from 0 to 8 so our k input given by user should be 8
        int k=(max-min)+1;

        // by default they have 0 as default value
        int[] count=new int[k];
        // counting occurances
        for(int i=0;i<n;i++){
            count[arr[i]-min]++;
        }
        for(int i=1;i<k;i++){
            count[i]=count[i-1]+count[i];
        }
        int[] output=new int[n];
        for(int i=n-1;i>=0;i--){
            output[count[arr[i]-min]-1]=arr[i];
            count[arr[i]-min]--;
        }
        for(int i=0;i<n;i++){
            arr[i]=output[i];
        }
    }
}