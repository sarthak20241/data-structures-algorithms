import java.util.*;
public class MergeTwoSortedArrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int[] arr1=new int[m];
        for(int i=0; i<m; i++){
            arr1[i]=sc.nextInt();
        }
        int n=sc.nextInt();
        int[] arr2=new int[n];
        for(int j=0;j<n;j++){
            arr2[j]=sc.nextInt();
        }
        int[] arr=new int[m+n];
        arr=mergeTwoSortedArrays(arr1,arr2,m,n);
        System.out.println(Arrays.toString(arr));
    }
    public static int[] mergeTwoSortedArrays(int[] arr1, int[] arr2, int m, int n){
        int[] arr=new int[m+n];
        int i=0;
        int j=0;
        while(i<m && j<n){
            if(arr1[i]<=arr2[j]){
                arr[i+j]=arr1[i];
                i++;
            }
            else{
                arr[i+j]=arr2[j];
                j++;
            }
        }
        while(i<m){
            arr[i+j]=arr1[i];
            i++;
        }
        while(j<n){
            arr[i+j]=arr2[j];
            j++;
        }
        return arr;
    }
}
