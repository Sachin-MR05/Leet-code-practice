class Solution {

    public int color(int n){
        if(n==-1) return 1;
        return -1;
    }
    public boolean isBipartite(int[][] graph) {

        int[] visited = new int[graph.length];



            for(int i =0;i<visited.length;i++){
                if(visited[i]==0){
                    visited[i] = 1;
                    if(!dfs(i,visited,graph)) return false;
                }
            }
        
        return true;
    }

    public  boolean dfs(int N,int[] visited,int[][] graph){
        for(int Node:graph[N]){


            if(visited[Node]==visited[N]) return false;
            if(visited[Node] == 0){
                visited[Node] = color(visited[N]);
                if(!dfs(Node,visited,graph)) return false;
            } 
        }
        return true;
    }
}