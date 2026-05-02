import java.util.*;
public class ba {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int[] a=new int[n];
            for(int i=0; i<n; i++){
                a[i]=sc.nextInt();
            }
            ArrayList<ArrayList<Integer>> l=new ArrayList<ArrayList<Integer>>();
            for(int i=0;i<k;i++){
                l.add(new ArrayList<Integer>());
            }
            boolean even=false;
            if(n%2==0){
                even=true;
            }
            for(int i=0;i<n;i++){
                int ind=a[i]%k;
                ArrayList<Integer> ar=l.get(ind);
                ar.add(a[i]);
            }
            int oind=-1;
            for(int i=0;i<k;i++){
                ArrayList<Integer> ar=l.get(i);
                if(even && ar.size()%2!=0){
                    System.out.println(-1);
                    break;
                }
                else if(!even && ar.size()%2!=0){
                    even=true;
                    oind=i;
                }
                Collections.sort(ar);
            }
            for(int i=0;i<k;i++){
                if(i==oind){
                    int maxD=0;
                    for(int j=0;j<n;j++){
                        
                    }
                }
            }
        }
    }
}
