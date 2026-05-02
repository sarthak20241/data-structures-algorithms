
import java.util.*;
public class bridgesInGraph {
    int time=0;
    
    public void bridgesInGraphUtil(ArrayList<ArrayList<Integer>> adj, int u, int[] low,int[] disc,boolean[] bridges,int[] parent,boolean[] visited,int count){
        visited[u]=true;
        disc[u]=low[u]=++time;
        for(int v:adj.get(u)){
            if(!visited[v]){
                parent[v]=u;

                bridgesInGraphUtil(adj,v,low,disc,bridges,parent,visited,count);
                low[u]=Math.min(low[u],low[v]);
                if(low[v]>disc[u]){
                    bridges[u]=true;
                    count++;
                    System.out.print(u+" "+v);
                }
            }
            else if(v!=parent[u]){
                low[u]=Math.min(low[u],disc[v]);
            }
        }
    }
    public void BridgesInGraph(ArrayList<ArrayList<Integer>> adj,int V){
        int[] low=new int[V];
        int[] disc=new int[V];
        boolean[] bridges=new boolean[V];
        int[] parent=new int[V];
        boolean[] visited=new boolean[V];
        Arrays.fill(parent,-1);
        for(int i=0;i<V;i++){
            if(!visited[i]){
                bridgesInGraphUtil(adj,i,low,disc,bridges,parent,visited,0);
            }
        }
    }
}
 