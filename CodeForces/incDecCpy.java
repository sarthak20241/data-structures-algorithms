import java.util.*;

public class incDecCpy {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            long[] a=new long[n];
            long[] b=new long[n+1];
            for(int i=0;i<n;i++){
                a[i]=sc.nextLong();
            }
            for(int i=0;i<n+1;i++){
                b[i]=sc.nextLong();
            }
            long res=1;
            long closest=a[0];
            boolean inRange=false;
            long lst=b[n];
            for(int i=0;i<n;i++){
                if(b[i]>=a[i] && lst<=b[i] && lst>=a[i]){
                    inRange=true;
                }
                else if(a[i]>b[i] && lst<=a[i] && lst>=b[i]){
                    inRange=true;
                }
                else if(!inRange){
                    if(Math.abs(closest-lst)>Math.abs(lst-a[i])){
                        closest=a[i];
                    }
                    if(Math.abs(closest-lst)>Math.abs(lst-b[i])){
                        closest=b[i];
                    }
                }
                res+=Math.abs(b[i]-a[i]);
            }
            if(!inRange){
                res+=Math.abs(closest-lst);
            }
            System.out.println(res);
        }
    }
}
