import java.util.*;
public class component {
    static class Pair{
        int i,j;
        int size;
        Pair(int i,int j) {
            this.i = i;
            this.j=j;
        }
    }
    static Pair[][] parent;
    public static Pair find(int i,int j){
        Pair p=parent[i][j];
        if(p.i==i && p.j==j){
            return p;
        }
        return find(p.i,p.j);
    }
    public static void union(int pi,int pj,int i,int j){
        Pair p_rep=find(pi,pj);
        Pair x_rep=find(i,j);
        if(x_rep.i==p_rep.i && x_rep.j==p_rep.j){
            return;
        }
        parent[x_rep.i][x_rep.j]=p_rep;
        
    }
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t--!=0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            sc.nextLine();
            char[][] g=new char[n][m];
            for(int i=0;i<n;i++){
                g[i]=sc.nextLine().toCharArray();
            }
            parent=new Pair[n][m];
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    parent[i][j]=new Pair(i,j);
                }
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(j>0 && g[i][j-1]=='#'){
                        union(i,j-1,i,j);
                    }
                    if(i>0 && g[i-1][j]=='#'){
                        union(i-1,j,i,j);
                    }
                }
            }
            HashMap<Pair,HashSet<Pair>> newVal=new HashMap<Pair,HashSet<Pair>>();
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if()
                }
            }
        }
    }
}
