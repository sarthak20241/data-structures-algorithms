import java.util.*;
public class goodprefixes {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            long[] a=new long[n];
            for(int i=0; i<n; i++){
                a[i]=sc.nextLong();
            }
            long[] max=new long[n];
            long[] preSum=new long[n];
            max[0]=a[0];
            preSum[0]=a[0];
            for(int i=1;i<n;i++){
                max[i]=Math.max(a[i],max[i-1]);
                preSum[i]=preSum[i-1]+a[i];
            }
            int res=0;
            for(int i=0;i<n;i++){
                if(preSum[i]==2*max[i]){
                    res++;
                }
            }
            System.out.println(res);
        }
    }
}
