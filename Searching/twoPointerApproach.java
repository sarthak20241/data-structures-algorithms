import java.util.*;
public class twoPointerApproach {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        //input array should be sorted
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //for those nikkamma users
        Arrays.sort(arr);
        int x=sc.nextInt();
        System.out.println("Pair found = "+pairSum(arr, x));
    }
    //returns the pair of elements whose sum is equal to x
    //input array is sorted
    //if there exists a pair then return true
    // else return false
    // here we utilise two pointer approach to solve it in linear time
    public static boolean pairSum(int[] arr,int x){
        int n=arr.length;
        //two pointers one pointing at start other at end
        int i=0;
        int j=n-1;
        while(i<j){
            if(arr[i]+arr[j]==x){
                return true;
            }
            else if(arr[i]+arr[j]>x){
                j--;
            }
            else{
                i++;
            }
        }
        return false;

    }
}
