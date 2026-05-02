import java.util.ArrayList;
import java.util.Stack;

public class kosaRaju {
    // counts/ prints the strongly connected components
    public int[] topologicalSort(ArrayList<ArrayList<Integer>> adj,int V){
        Stack<Integer> st=new Stack<Integer>();
        boolean[] visited=new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
                DFS(adj,V,i,visited,st);
            }
        }
        int[] res=new int[V];
        int idx=0;
        while(!st.isEmpty()){
            res[idx]=st.pop();
            idx++;
        }
        return res;
    }
    public void DFS(ArrayList<ArrayList<Integer>> adj, int V,int s,boolean[] visited
    ,Stack<Integer> st){
        visited[s]=true;
        for(int v: adj.get(s)){
            if(!visited[v]){
                DFS(adj,V,v,visited,st);
            }
        }
        st.push(s);
    }
    public void DFS(ArrayList<ArrayList<Integer>> adj, int V,int s,boolean[] visited){
        visited[s]=true;
        for(int v: adj.get(s)){
            if(!visited[v]){
                DFS(adj,V,v,visited);
            }
        }
        System.out.print(s+" ");
        
    }
    public int kosaraju(int V, ArrayList<ArrayList<Integer>> adj)
    {
        //code here
        int[] topsort=topologicalSort(adj,V);
        ArrayList<ArrayList<Integer>> rev=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<V;i++){
            rev.add(new ArrayList<Integer>());
        }
        for(int i=0;i<V;i++){
            for(int u: adj.get(i)){
                rev.get(u).add(i);
            }
        }
        boolean[] visited=new boolean[V];
        int res=0;
        
        for(int u: topsort){
            if(!visited[u]){
                DFS(rev,V,u,visited);
                res++;
                System.out.println();
            }
        }
        return res;
    }
}
