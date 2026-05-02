import java.util.*;
public class primsAlgorithm{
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
    //naive implementation
    public int PrimsAlgorithm(ArrayList<ArrayList<Pair>> adj,int V){
        int[] key=new int[V];
        Arrays.fill(key,Integer.MAX_VALUE);
        key[0]=0;
        int res=0;
        boolean[] mSet=new boolean[V];
        for(int count=0;count<V;count++){
            int u=-1;
            for(int v=0;v<V;v++){
                if(!mSet[v] && (u==-1||key[v]<key[u])){
                    u=v;
                }
            }
            mSet[u]=true;
            res+=key[u];
            for(int v=0;v<V;v++){
                if(!mSet[v] && adj.get(u).get(v).wt<key[v]){
                    key[v]=adj.get(u).get(v).wt;
                }
            }
        }
        return res;
    }

    //optimized implementation
    public int PrimsAlgorithmOpt(ArrayList<ArrayList<Pair>> adj,int V){
        int res=0;
        PriorityQueue<Pair> pq=new PriorityQueue<Pair>();
        pq.add(new Pair(0,0));
        boolean[] mSet=new boolean[V];
        while(!pq.isEmpty()){
            Pair p=pq.poll();
            int u=p.v;
            int wt=p.wt;
            res+=wt;
            if(mSet[u]){
                continue;
            }
            mSet[u]=true;
            for(Pair t: adj.get(u)){
                int v=t.v;
                int w=t.wt;
                if(!mSet[v]){
                    pq.add(new Pair(v,w));
                }
                
            }
        }
        return res;
    }
}