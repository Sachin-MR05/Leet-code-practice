class Solution {
    public int findCircleNum(int[][] isConnected) {
        int m = isConnected.length;
        int n = isConnected[0].length;

        boolean[] visited = new boolean[m];

        int provinces = 0;
        for(int i =0;i<m;i++){
            if(!visited[i]){
                provinces++;
                dfs(i,visited,isConnected);
            }
        }
        return provinces;
    }
    public void dfs(int Node,boolean[] visited ,int[][] isConnected){
    
    visited[Node]=true;

        for(int i =0;i<isConnected[Node].length;i++){
            if(isConnected[Node][i] == 1 && !visited[i])
            dfs(i,visited,isConnected);
        }
    }
}