import java.util.*;
public class deletion{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int element=sc.nextInt();   //element to delete
        n=delete(arr,n,element);

        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
    static int delete(int[] arr,int n,int element){ //function to delete element from array it returns the updated size of array
        int ind=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==element){
                ind=i;
                break;
            }
        }
        if(ind==-1){
            return n;   //element not found so the size of array remains same
        }
        for(int i=ind+1;i<n;i++){
            arr[i-1]=arr[i];
        }
        return n-1;    //updated size of array after deletion of an element
    }
}