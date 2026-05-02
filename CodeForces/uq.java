import java.util.*;
public class uq {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            sc.nextLine();
            char[] A=new char[n];
            int[] ind=new int[m];
            char[] C=new char[m];
            A=sc.nextLine().toCharArray();
            for(int i=0;i<m;i++){
                ind[i]=sc.nextInt();
            }
            sc.nextLine();
            C=sc.nextLine().toCharArray();
            Arrays.sort(C);
            Arrays.sort(ind);
            int ctr=0;
            for(int i=0;i<m;i++){
                if(i>0){
                    if(ind[i-1]==ind[i]){
                        continue;
                    }
                }
                A[ind[i]-1]=C[ctr];
                ctr++;
            }
            System.out.println(new String(A));
        }
    }
}
