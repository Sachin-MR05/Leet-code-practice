class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        boolean[] visited = new boolean[adj.size()];
        for(int N =0;N<adj.size();N++){
            
            if(!visited[N] && dfs(N,adj,visited,-1)) return true;
        }
        return false;
    }
    public boolean dfs(int Node,ArrayList<ArrayList<Integer>> adj, boolean[] visited,int parent){
        
        visited[Node] = true;
        
        for(int N: adj.get(Node)){
            if(N == parent) continue;
            if(visited[N]) return true;
            if(dfs(N,adj,visited,Node)) return true;
        }
        return false;
    }
}