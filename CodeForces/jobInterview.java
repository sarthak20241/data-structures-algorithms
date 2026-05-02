import java.util.*;
public class jobInterview {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            int[] a=new int[n+m+1];
            int[] b=new int[n+m+1];
            TreeSet<Integer> betterProg =new TreeSet<Integer>();
            // TreeSet<Integer> betterTest=new TreeSet<Integer>();
            for(int i=0;i<n+m+1;i++){
                a[i]=sc.nextInt();
                b[i]=sc.nextInt();
                if(a[i]>b[i]){
                    betterProg.add(i);
                }
                // else{
                //     betterTest.add(i);
                // }
            }
            for(int i=0;i<n;i++){
                
            }
        }
    }
}
