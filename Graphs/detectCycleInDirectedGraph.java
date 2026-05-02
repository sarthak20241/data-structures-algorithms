import java.util.*;
public class detectCycleInDirectedGraph {


    //dfs method
    public boolean DFS(ArrayList<ArrayList<Integer>> adj, int s, boolean[] visited,boolean[] recStack){
        visited[s]=true;
        recStack[s]=true;
        for(int v: adj.get(s)){
            if(!recStack[v] && DFS(adj,v,visited,recStack)){
                return true;
            }
            else if(recStack[v]){
                return true;
            }
        }
        recStack[s]=false;
        return false;
    }
    public boolean detectCycle(ArrayList<ArrayList<Integer>> adj, int V){
        boolean[] visited=new boolean[V];
        boolean[] recStack=new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
                if(DFS(adj,i,visited,recStack)){
                    return true;
                }
            }
        }
        return false;
    }

    //using topological sort
    //kahn's algorithm
    public boolean detectCycleUsingTopologicalSort(ArrayList<ArrayList<Integer>> adj, int V){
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
        int count=0;
        while(!q.isEmpty()){
            int u=q.poll();
            count++;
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
        return (count!=V);
    }

}
