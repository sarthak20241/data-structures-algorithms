import java.util.*;
public class articulationPoint {
    int time;

    public void ArticulationPointUtil(ArrayList<ArrayList<Integer>> adj,int u,int[] low,int[] disc,int[] parent,boolean[] visited,boolean[] ap, int V){
        visited[u]=true;
        low[u]=disc[u]=++time;
        int children=0;
        for(int v: adj.get(u)){
            if(!visited[v]){
                children++;
                parent[v]=u;
                ArticulationPointUtil(adj, v, low, disc,parent, visited, ap, V);
                low[u]=Math.min(low[u],low[v]);
                if(parent[u]==-1 && children>1){
                    ap[u]=true;
                }
                if(parent[u]!=-1 && disc[u]<=low[v]){
                    ap[u]=true;
                }
            }
            else if(v!=parent[u]){
                low[u]=Math.min(low[u],disc[v]);
            }
        }
    }
    public void ArticulationPoint(ArrayList<ArrayList<Integer>> adj, int V){
        int[] low=new int[V];
        int[] disc=new int[V];
        int[] parent=new int[V];
        boolean[] ap=new boolean[V];
        boolean[] visited=new boolean[V];
        
        for(int i=0;i<V;i++){
            parent[i]=-1;
        }
        for(int i=0;i<V;i++){
            if(!visited[i]){
                ArticulationPointUtil(adj,i,low,disc,parent,visited,ap,V);
            }
        }
        for(int i=0;i<V;i++){
            if(ap[i]){
                System.out.print(i+" ");
            }
        }
    }
}
