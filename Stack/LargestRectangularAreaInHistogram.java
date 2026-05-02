import java.util.*;
public class LargestRectangularAreaInHistogram {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(getLargestRectangularAreaInHistogram2(arr));
    }

    public static int getLargestRectangularAreaInHistogram2(int[] arr){
        int n=arr.length;
        int max=-1;
        ArrayDeque<Integer> st=new ArrayDeque<Integer>();
        for(int i=0;i<n;i++){
            int curr=0;
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                int tp=st.pop();
                curr=st.isEmpty()?i*arr[tp]:(i-st.peek()-1)*arr[tp];
                max=Math.max(max,curr);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int tp=st.pop();
            int curr=st.isEmpty()?n*arr[tp]:(n-st.peek()-1)*arr[tp];
            max=Math.max(max,curr);
        }
        return max;
    }
    public static int getLargestRectangularAreaInHistogram(int[] arr){
        int n=arr.length;
        int[] ps=getPreviousSmaller(arr);
        int[] ns=getNextSmaller(arr);
        int max=-1;
        int curr=0;
        for(int i=0;i<n;i++){
            curr=arr[i];
            curr+=((i-ps[i])-1)*arr[i];
            curr+=((ns[i]-i)-1)*arr[i];
            //System.out.println(max);
            max=Math.max(max,curr);
        }
        return max;

    }
    public static int[] getNextSmaller(int[] arr){
        ArrayDeque<Integer> st=new ArrayDeque<Integer>();
        int n=arr.length;
        int[] ns=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            ns[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
        // for(int i=0;i<n;i++){
        //     System.out.print(ns[i]+" ");
        // }
        // System.out.println();
        return ns;
    }
    public static int[] getPreviousSmaller(int[] arr){
        ArrayDeque<Integer> st=new ArrayDeque<Integer>();
        int n=arr.length;
        int[] ps=new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            ps[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        // for(int i=0;i<n;i++){
        //     System.out.print(ps[i]+" ");
        // }
        // System.out.println();
        return ps;
    }
}
