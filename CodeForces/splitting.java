import java.util.*;
public class splitting {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0; i<n; i++){
                a[i]=sc.nextInt();
            }
            solve(a, n);
        }
    }
    public static void solve(int[] a,int n){
        if(a[0]==a[n-1]){
            System.out.println("NO");
            return;
        }
        int diff=a[n-1]-a[0];
        boolean[] grp=new boolean[n];   //false represents red
        grp[0]=true; 
        grp[n-1]=true;
        int i=1;
        int j=n-2;
        while(i<=j){
            if(a[j]-a[i]==diff){
                grp[j]=true;
                j--;
            }
            else{
                break;
            }
        }
        String res="";
        for(int k=0;k<grp.length;k++){
            if(grp[k]){
                res+="B";
            }
            else{
                res+="R";
            }
        }
        System.out.println("YES");
        System.out.println(res);


    }
}
