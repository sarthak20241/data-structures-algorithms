import java.util.*;
public class tarjansAlgorithm {
    //finds strongly connected components
    int time=0;
    public void TarjansAlgorithmUtil(ArrayList<ArrayList<Integer>> adj,int u, int V,int[] low,int[] disc,boolean[] stackmember,Stack<Integer> st){
        stackmember[u]=true;
        st.push(u);
        disc[u]=low[u]=++time;
        for(int v:adj.get(u)){
            if(disc[v]==-1){

                TarjansAlgorithmUtil(adj, v, V, low, disc,stackmember,st);

                low[u]=Math.min(low[v],low[u]);
                
            }
            else if(stackmember[v]){
                low[u]=Math.min(low[u],disc[v]);
            }

        }
        int w=-1;
        if(low[u]==disc[u]){
            while(w!=u){
                w=st.pop();
                System.out.print(w+" ");
                stackmember[w]=false;
            }
            System.out.println();
        }   
    }
    public void TarjansAlgorithm(ArrayList<ArrayList<Integer>> adj, int V){
        int[] low=new int[V];
        int[] disc=new int[V];
        boolean[] stackmember=new boolean[V];
        Stack<Integer> st=new Stack<Integer>();
    
        Arrays.fill(disc,-1);
        Arrays.fill(low,-1);
        for(int i=0;i<V;i++){
            if(disc[i]==-1){
                TarjansAlgorithmUtil(adj, i, V, low, disc,stackmember,st);
            }
        }
    }
}
