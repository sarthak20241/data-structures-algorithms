import java.util.*;
public class breadthFirstSearch {
    //version 1
    //v is the no. of vertex
    // s is the source print bfs from source 
    public void BFS(ArrayList<ArrayList<Integer>> adj, int V,int s,boolean[] visited){
        Queue<Integer> q=new LinkedList<Integer>();
        q.add(s);
        visited[s]=true;
        while(!q.isEmpty()){
            int u=q.poll();
            System.out.print(u+" ");
            
            for(int v: adj.get(u)){
                if(!visited[v]){
                    q.add(v);
                    visited[v]=true;
                }
            }
        }
    }

    //version 2
    // no source given
    // task to print all vertex
    // even the disconnected ones
    public void BFSDis(ArrayList<ArrayList<Integer>> adj,int V){
        boolean visited[]=new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
                BFS(adj,V,i,visited);
            }
        }

    }
}
