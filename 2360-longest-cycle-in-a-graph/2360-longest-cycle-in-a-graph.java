class Solution {
    public int longestCycle(int[] edges) {
        int n = edges.length;

        int[] visited = new int[n];
        int timer = 0;

        Arrays.fill(visited,-1);
        int ans = -1;

        for(int i =0;i<n;i++){
            if( visited[i] != -1) continue;

            int startTime = timer;
            int Node = i;

            while(Node != -1 && visited[Node]== -1){
                visited[Node] = timer++;
                Node = edges[Node];
            }
            if(Node!=-1 && visited[Node] >= startTime){
                ans = Math.max(ans,timer - visited[Node]);
            }
        }
        return ans;
    }
}