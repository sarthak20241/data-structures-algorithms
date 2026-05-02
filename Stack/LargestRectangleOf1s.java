import java.util.*;
public class LargestRectangleOf1s {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int[][] arr=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println(getLargestRectangleOf1s(arr,r ,c));
    }
    public static int getLargestRectangleOf1s(int[][] arr,int r, int c){
        int max=0;
        int curr=0;
        int[] rw=arr[0];
        curr=getLargestRectangularAreaInHistogram(rw);
        max=Math.max(curr,max);
        for(int i=1;i<r;i++){
            rw=addLastRow(rw, arr[i], c);
            curr=getLargestRectangularAreaInHistogram(rw);
            max=Math.max(max,curr);
        }
        return max;
    }
    public static int[] addLastRow(int[] r1,int[] r2,int c){
        for(int i=0;i<c;i++){
            if(r2[i]==1){
                r2[i]+=r1[i];
            }
        }
        return r2;
    }
    public static int getLargestRectangularAreaInHistogram(int[] arr){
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

}
