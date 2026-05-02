import java.util.*;
public class topologicalSorting {
    //using bfs method
    public void TopologicalSort(ArrayList<ArrayList<Integer>> adj, int V){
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
        
        while(!q.isEmpty()){
            int u=q.poll();
            System.out.print(u+" ");
            for(int v: adj.get(u)){
                if(!visited[v]){
                    indegree[v]--;
                    if(indegree[v]==0){
                        q.add(v);
                    }
                }
            }
        }
    }

    //using dfs method
    public void TopologicalSortUsingDFS(ArrayList<ArrayList<Integer>> adj, int V){
        boolean visited[]=new boolean[V];
        Stack<Integer> st=new Stack<Integer>();
        for(int i=0;i<V;i++){
            if(!visited[i]){
                DFS(adj,i,visited,st);
            }
        }
        while(!st.isEmpty()){
            System.out.print(st.pop()+" ");
        }
    }
    public void DFS(ArrayList<ArrayList<Integer>> adj,int s, boolean[] visited,Stack<Integer> st){
        visited[s]=true;
        for(int v: adj.get(s)){
            if(!visited[v]){
                DFS(adj,s,visited,st);
            }
        }
        st.add(s);
    }
}
