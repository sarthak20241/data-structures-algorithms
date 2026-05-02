import java.util.*;
public class dijkstrasAlgorithm {

    //naive implementation
    //finds shortest distance from every vertex in weighted graph from source s
    public int[] dijkstras(int graph[][],int s){
        int V=graph.length;
        int[] dist=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[s]=0;
        boolean[] fin=new boolean[V];
        for(int count=0;count<V-1;count++){
            int u=-1;
            for(int v=0;v<V;v++){
                if(!fin[v] && (u==-1||dist[v]<dist[u])){
                    u=v;
                }
            }
            fin[u]=true;
            for(int v=0;v<V;v++){
                if(!fin[v] && graph[u][v]!=0){
                    dist[v]=Math.min(dist[v],dist[u]+graph[u][v]);
                }
            }
        }
        return dist;
    }


    class Pair implements Comparable<Pair>{
        int v;  // vertex
        int dist; //weight of edge
        Pair(int v,int dist){
            this.v=v;
            this.dist=dist;
        }
        public int compareTo(Pair p){
            return this.dist-p.dist;
        }
    }
    //optimized implementation
    //finds shortest distance from 
    public int[] dijkstrasOpt(ArrayList<ArrayList<Pair>> adj, int s, int V){
        int[] dist=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        PriorityQueue<Pair> pq=new PriorityQueue<Pair>();
        dist[s]=0;
        boolean[] fin=new boolean[V];
        pq.add(new Pair(s,0));
        while(!pq.isEmpty())
        {
            Pair t=pq.poll();
            int u=t.v;
            if(fin[u]){
                continue;
            }
            fin[u]=true;
            for(Pair p: adj.get(u)){
                if(!fin[p.v]){
                    dist[p.v]=Math.min(dist[p.v],p.dist+dist[u]);
                    pq.add(new Pair(p.v,dist[p.v]));
                }
            }
        }

        return dist;
    }
}
