import java.util.*;
public class matrixStable {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            int[][] A=new int[n][m];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    A[i][j]=sc.nextInt();
                }
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    int nmax=Integer.MIN_VALUE;
                    if(i>0){
                        int up=A[i-1][j];
                        nmax=Math.max(nmax,up);
                    }
                    if(j>0){
                        int left=A[i][j-1];
                        nmax=Math.max(nmax,left);
                    }
                    if(i<n-1){
                        int down=A[i+1][j];
                        nmax=Math.max(nmax,down);
                    }
                    if(j<m-1){
                        int right=A[i][j+1];
                        nmax=Math.max(nmax, right);
                    }
                    if(nmax<A[i][j]){
                        A[i][j]=nmax;
                    }
                }

            }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(A[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
}
