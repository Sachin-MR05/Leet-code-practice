class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        if(grid[0][0] == 1 || grid[m-1][n-1]== 1) return -1;

        grid[n-1][m-1]=-1;
        
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0,0});
        grid[0][0] = 1;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            int[][] directions = {{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1},{-1,0},{1,0}};

            for(int[] dire:directions){
                int nr = r+ dire[0];
                int nc = c+ dire[1];

                if(nc >=0 && nr >=0 && nr < m && nc < n && (grid[nr][nc] == 0 || grid[nr][nc] == -1) ){
                    q.offer(new int[]{nr,nc});
                    grid[nr][nc] = grid[r][c] + 1;
                }
            }
        }
        return grid[n-1][m-1];
    }
}