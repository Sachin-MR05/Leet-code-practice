class Solution {
    public void solve(char[][] board) {
    
        int m = board.length;
        int n = board[0].length;
        boolean visited[][] = new boolean[m][n]; 

       for(int j =0;j<n;j++){
            dfs(0,j,board);
            dfs(m-1,j,board);
       }

        for(int i = 0;i<m;i++){
            dfs(i,0,board);
            dfs(i,n-1,board);
        }
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(board[i][j]=='O') board[i][j] = 'X';
                if(board[i][j]=='#') board[i][j] = 'O';
            }
        }
    }
    public void dfs(int r,int c, char[][] board){

        int m = board.length;
        int n = board[0].length;
        
        if(r<0 || c<0 || r>=m || c >=n) return ;

        if(board[r][c] == 'X') return;
        
        if(board[r][c] == '#') return;
        
        board[r][c] = '#';


        dfs(r+1,c,board);
        dfs(r-1,c,board);
        dfs(r,c+1,board);
        dfs(r,c-1,board);
    }
}