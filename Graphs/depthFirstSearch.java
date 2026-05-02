
import java.util.*;
public class depthFirstSearch {
    public void DFS(ArrayList<ArrayList<Integer>> adj, int V,int s,boolean[] visited){
        System.out.print(s+" ");
        visited[s]=true;
        for(int v: adj.get(s)){
            if(!visited[v]){
                DFS(adj,V,s,visited);
            }
        }
    }

    //starts from here
    public void DFSDis(ArrayList<ArrayList<Integer>> adj,int V){
        boolean[] visited=new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
                DFS(adj,V,i,visited);
            }
        }
    }
}
