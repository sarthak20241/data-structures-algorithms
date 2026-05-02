import java.util.*;
public class RadixSort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        radixSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }
    public static void radixSort(int[] arr,int n){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        for(int exp=1;max/exp>0;exp*=10){
            countingSort(arr, n, exp);
        }
    }

    public static void countingSort(int[] arr,int n, int exp){
       
        // by default they have 0 as default value
        int[] count=new int[10];
        // counting occurances
        for(int i=0;i<n;i++){
            count[(arr[i]/exp)%10]++;
        }
        for(int i=1;i<10;i++){
            count[i]=count[i-1]+count[i];
        }
        int[] output=new int[n];
        for(int i=n-1;i>=0;i--){
            output[count[(arr[i]/exp)%10]-1]=arr[i];
            count[(arr[i]/exp)%10]--;
        }
        for(int i=0;i<n;i++){
            arr[i]=output[i];
        }
    }
}
