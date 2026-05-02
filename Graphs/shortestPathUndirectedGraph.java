import java.util.*;
public class shortestPathUndirectedGraph {

    //using bfs approach
    public int[] shortestDistanceFromSource(ArrayList<ArrayList<Integer>> adj,int V,int s){
        int[] dist=new int[V];
        boolean[] visited=new boolean[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[s]=0;
        Queue<Integer> q=new ArrayDeque<Integer>();
        q.add(s);
        visited[s]=true;
        while(!q.isEmpty()){
            int u=q.poll();
            for(int v: adj.get(u)){
                if(!visited[v]){
                    q.add(v);
                    dist[v]=dist[u]+1;
                    visited[v]=true;
                }
            }
        }
        return dist;
    }
}
