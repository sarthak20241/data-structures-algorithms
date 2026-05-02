import java.util.*;
public class StockSpan {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[] res=stockSpan(arr);
        for(int i=0;i<n;i++){
            System.out.println(res[i]);
        }
    }

    public static int[] stockSpan(int[] arr){
        int n=arr.length;
        int[] span=new int[n];
        ArrayDeque<Integer> st=new ArrayDeque<Integer>();
        // st.push(0);
        // span[0]=1;
        for(int i=0;i<n;i++){

            while(!st.isEmpty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            span[i]=st.isEmpty()?i+1:i-st.peek();
            st.push(i);
            
        }
        return span;
        
    }

}

