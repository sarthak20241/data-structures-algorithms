import java.util.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class contest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        
        while(t--!=0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            // boolean res=true;
            // ArrayList<Integer> list=new ArrayList<Integer>();
            // for(int i=0;i<n;i++){
            //     if(!(list.contains(a[i]))){
            //         list.add(a[i]);
            //     }
            //     else{
            //         if(!(a[i]==a[i-1])){
            //             res=false;
            //             break;
            //         }
            //     }
            // }
            // if(res){
            //     System.out.println("YES");
            // }
            // else{
            //     System.out.println("NO");
            // }
            int max=a[n-1];
            boolean result=true;
            boolean inc=true;
            for(int i=n-2;i>=0;i--){
                if(inc && a[i]<a[i+1]){
                    inc=false;
                }
                else if(!inc && a[i]>a[i+1]){
                    result=false;
                }
            }
            if(result){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
            
    }
            
}
class FastReader {
    BufferedReader br;
    StringTokenizer st;

    public FastReader()
    {
        br = new BufferedReader(
            new InputStreamReader(System.in));
    }

    String next()
    {
        while (st == null || !st.hasMoreElements()) {
            try {
                st = new StringTokenizer(br.readLine());
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
        return st.nextToken();
    }

    int nextInt() { return Integer.parseInt(next()); }

    long nextLong() { return Long.parseLong(next()); }

    double nextDouble()
    {
        return Double.parseDouble(next());
    }

    String nextLine()
    {
        String str = "";
        try {
            if(st.hasMoreTokens()){
                str = st.nextToken("\n");
            }
            else{
                str = br.readLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return str;
    }
}
    

