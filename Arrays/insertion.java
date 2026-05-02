import java.util.*;
public class insertion{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int cap=sc.nextInt();   //cap is the maximum capacity of array
        int[] arr=new int[cap];
        int n=sc.nextInt();   //n is the current size of array or the number of elements filled
        //if cap==n then we cannot insert more elements
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int pos=sc.nextInt();
        int element=sc.nextInt();
        
        n=insert(arr,n,cap,pos,element);    //updates the array and return the updated current size of array after insertion
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
    static int insert(int[] arr,int n,int cap,int pos,int element){ //updates the array and return the updated current size of array after insertion
        if(n==cap){
            return n;
        }
        
        for(int i=n-1;i>=pos-1;i--){    //shifting all the elements from index pos-1 to n to one place forward
            arr[i+1]=arr[i];
        }
        arr[pos-1]=element; //inserting element after shifting rest elements
        
        return n+1; //current array size is increased by 1 after insertion
    }
}
