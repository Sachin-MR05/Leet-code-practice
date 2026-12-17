class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int m = heights.length;
        int n = heights[0].length;

        boolean pacific[][] = new boolean[m][n];
        boolean atlantic[][] = new boolean[m][n];
        
        for(int j =0;j<n;j++){

            dfs(0,j,heights,pacific);
            dfs(m-1,j,heights,atlantic);
        }

        for(int i =0;i<m;i++){
            dfs(i,0,heights,pacific);
            dfs(i,n-1,heights,atlantic);
        }
        List<List<Integer>> result = new ArrayList<>();
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                if(pacific[i][j] && atlantic[i][j]){

                    List<Integer> list = new ArrayList<>();
                    list.add(i);
                    list.add(j);
                    result.add(list);
                }
            }
        }
        return result;
    }

    public void dfs(int r,int c,int[][] heights,boolean[][] visited){
        int m = heights.length;
        int n = heights[0].length;

        visited[r][c] = true;
        int[][] dire = {{1,0},{-1,0},{0,1},{0,-1}};

        for(int[] d: dire ){
            int nr = r+d[0];
            int nc = c+d[1];

            if(nr<0 || nc<0 || nr>=m|| nc>=n || visited[nr][nc] || heights[nr][nc] < heights[r][c]) continue;


            dfs(nr,nc,heights,visited);

        }
    }
}