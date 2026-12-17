class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        

        for(int i =0;i<adj.size();i++){
            boolean visited[] = new boolean[adj.size()];
            if(dfs(i,adj,visited)) return true;
        }
        return false;
    }
    
    public boolean dfs(int Node,ArrayList<ArrayList<Integer>> adj, boolean[] visited){
        
        visited[Node] = true;
        
        for(int N:adj.get(Node)){
            
            if(visited[N]) return true;
            
            boolean contains = dfs(N,adj,visited);
            
            if(contains) return true;
            
        }
        visited[Node] = false;
        return false;
    }
}