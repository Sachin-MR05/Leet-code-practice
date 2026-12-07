class Solution {

    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        int target = (1<<n)-1;
        boolean[][] visited = new boolean[n][1<<n];
        Deque<int[]> q =new  ArrayDeque<>();

        for(int i = 0;i<n;i++){
            int mask = (1<<i);
            int dist = 0;
            int node = i;
            
            q.offer(new int[]{node,dist,mask});
        }
        while(!q.isEmpty()){
            int[] curr = q.pop();
            int node  = curr[0];
            int dist = curr[1];
            int mask = curr[2];
            if(target == mask) return dist;

            for(int nearest : graph[node]){
                int newMask = mask|(1 << nearest);
                if(!visited[nearest][newMask]){
                    visited[nearest][newMask]= true;

                    int newdist = dist+1;
                    q.offer(new int[]{nearest,newdist,newMask});
                }
            }
        }
        return -1;
    }
}