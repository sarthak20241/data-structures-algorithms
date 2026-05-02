import java.util.*;
public class game {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            long[] A=new long[n];
            
            
            for(int i=0; i<n; i++){
                A[i]=sc.nextLong();
                
            }
            long ans=Long.MAX_VALUE;
            long res=Long.MAX_VALUE;
            for(int i=0;i<n-1;i++){
                ans=Math.max(A[i],A[i+1]);
                res=Math.min(res,ans);
            }
            
            
            res--;
            System.out.println(res);
            
        }
    }
}
