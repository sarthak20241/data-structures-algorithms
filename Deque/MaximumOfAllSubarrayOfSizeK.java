import java.util.Deque;
import java.util.*;

public class MaximumOfAllSubarrayOfSizeK {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        printMaximumOfAllSubarrayOfSizeK(arr, k);
    }

    public static void printMaximumOfAllSubarrayOfSizeK(int[] arr,int k){
        int n=arr.length;
        Deque<Integer> q=new LinkedList<Integer>();
        for(int i=0;i<k;i++){
            while(!q.isEmpty() && arr[i]>=arr[q.peekLast()]){
                q.removeLast();
            }
            q.addLast(i);
        }
        for(int i=k;i<n;i++){
            System.out.println(arr[q.peekFirst()]);
            while(!q.isEmpty() && q.peekFirst()<=i-k){
                q.removeFirst();
            }
            while(!q.isEmpty() && arr[i]>=arr[q.peekLast()]){
                q.removeLast();
            }
            q.addLast(i);
        }
        System.out.println(arr[q.peekFirst()]);
    }
}
