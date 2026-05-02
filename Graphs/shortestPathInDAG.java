import java.util.*;
public class shortestPathInDAG {


    class Pair{
        int v;  // vertex
        int wt; //weight of edge
        Pair(int v,int wt){
            this.v=v;
            this.wt=wt;
        }
    }
    //finds the shortest path from the source vertex to every vertex in directed acyclic graph- weighted graph
    public int[] shortestPathInDirectedAcyclicGraph(ArrayList<ArrayList<Pair>> adj, int V,int s){
        int[] dist=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[s]=0;
        int[] tsort=new int[V];
        for(int u:tsort){
            for(Pair p: adj.get(u)){
                if(p.wt+dist[u]<dist[p.v]){
                    dist[p.v]=dist[u]+p.wt;
                }
            }
        }
        return dist;
    }
    public int[] TopologicalSort(ArrayList<ArrayList<Integer>> adj, int V){
        int[] indegree=new int[V];
        for(int i=0;i<V;i++){
            for(int v:adj.get(i)){
                indegree[v]++;
            }
        }
        
        boolean[] visited=new boolean[V];
        Queue<Integer> q=new ArrayDeque<Integer>();
        for(int i=0;i<V;i++){
            if(indegree[i]==0){
                q.add(i);
                visited[i]=true;
            }
        }
        int[] res=new int[V];
        int i=0;
        while(!q.isEmpty()){
            int u=q.poll();
            res[i]=u;
            i++;
            //System.out.print(u+" ");
            for(int v: adj.get(u)){
                if(!visited[v]){
                    indegree[v]--;
                    if(indegree[v]==0){
                        q.add(v);
                    }
                }
            }
        }
        return res;
    }

}
