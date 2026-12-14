class Solution {

    public int countPyramids(int[][] grid) {
        int result = count(grid);
        flip(grid);
        result += count(grid);
        return result;
    }

    private int count(int[][] grid){
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];

        for(int[] row : dp) Arrays.fill(row,-1);

        int total = 0;

        for(int i = m-1; i>=0;i--){
            for(int j = n-1;j>=0;j--){
                if(grid[i][j]==1){
                    if(i ==m-1 || j ==0 || j==n-1){
                        dp[i][j] =0;
                    }else{
                        dp[i][j] = Math.min(dp[i+1][j-1],
                                Math.min(dp[i+1][j], dp[i+1][j+1])) +1;
                        }
                    total +=dp[i][j];
                }
            }
        }
    return  total;
    }
    private void flip(int[][] grid){
        int top =0, bottom = grid.length -1;
        while(top <bottom){
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
            top++;
            bottom--;
        }
    }
}
