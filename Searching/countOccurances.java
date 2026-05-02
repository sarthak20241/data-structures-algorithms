import java.util.*;

public class countOccurances {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ele=sc.nextInt();

        System.out.println("count occurances = "+countOccurancesSorted(arr, n, ele));
    }
    // counts number of occurances in sorted array
    public static int countOccurancesSorted(int[] arr,int n,int ele){
        
        int find=firstOccurance.iFirstOccuranceSorted(arr, ele);
        int lind=lastOccurance.iLastOccuranceSorted(arr,ele);
        if(find==-1){
            return 0;
        }
        else{
            return (lind-find)+1;
        }
       
    }
}
