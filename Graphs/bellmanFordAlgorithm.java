import java.util.*;
public class bellmanFordAlgorithm {
    //bellman ford algorithm finds shortest distance even when there are negative weights
    class Pair implements Comparable<Pair>{
        int v;  // vertex
        int wt; //weight of edge
        Pair(int v,int wt){
            this.v=v;
            this.wt=wt;
        }
        public int compareTo(Pair p){
            return this.wt-p.wt;
        }
    }
    public int[] bellmanFord(ArrayList<ArrayList<Pair>> adj,int V,int s){
        int[] dist=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[s]=0;
        for(int count=0;count<V-1;count++)
        for(int u=0;u<V;u++){
            for(Pair v: adj.get(u)){
                if(dist[v.v]<dist[u]+v.wt){
                    dist[v.v]=dist[u]+v.wt;
                }
            }
        }
       for(int u=0;u<V;u++){
            for(Pair v: adj.get(u)){
                if(dist[v.v]>dist[u]+v.wt){
                    System.out.println("Negative Weight Cycle Found");
                }
            }
        }
        return dist;
    }

    public static void main(String[] args){
        long a=Long.MIN_VALUE;
        int b=(int)a;
    
        System.out.println(b);
    }
}
