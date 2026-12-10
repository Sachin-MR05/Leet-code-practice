
class Solution {
    public int containVirus(int[][] isInfected) {
        int m = isInfected.length;
        int n = isInfected[0].length;

        int[][] dire = {{1,0},{-1,0},{0,1},{0,-1}};
        int totalWalls = 0;

        while(true){
            boolean[][] visited = new boolean[m][n];

            List<List<Integer>> regions = new ArrayList<>();
            List<Set<Integer>> threats = new ArrayList<>();
            List<int[]> wallsCount = new ArrayList<>();

            for(int i =0;i<m;i++){
                for(int j = 0;j<n;j++){

                    if(isInfected[i][j] == 1 && !visited[i][j]){
                    List<Integer> cells = new ArrayList<>();
                    Set<Integer> thretended = new HashSet<>();
                    int[] walls = {0};
                        dfs(i,j,isInfected,visited,cells,thretended,walls,dire);
                    regions.add(cells);
                    threats.add(thretended);
                    wallsCount.add(walls);
                    }

                }
            }

            if(regions.isEmpty()) break;

            int maxIndex = -1;
            int max = 0;
            for(int i = 0;i<threats.size();i++){
                if(threats.get(i).size()>max){
                    max = threats.get(i).size();
                    maxIndex = i;
                }
            }

            if(max == 0) break;

            totalWalls+=wallsCount.get(maxIndex)[0];

            for(int num : regions.get(maxIndex) ){
                int r = num /n;
                int c = num %n;

                isInfected[r][c] = 2;

            }

            for(int i = 0;i<threats.size();i++){
                if(i == maxIndex) continue;

                for(int num : threats.get(i)){
                    int r = num /n;
                    int c = num % n;

                    isInfected[r][c] = 1;
                }
            }
        }
        return totalWalls;
    }

    public void dfs(int r, int c,int[][] isInfected,boolean[][] visited,List<Integer> cells,Set<Integer> thretended, int[] walls, int[][] dire){

        int m = isInfected.length;
        int n = isInfected[0].length;

        visited[r][c] = true;
        cells.add(r*n+c);

        for(int[] arr: dire){
            int nr = r+arr[0];
            int nc = c+arr[1];

            if(nr < 0 || nc < 0 || nr >= m || nc >= n){
                continue;
            }
            if(isInfected[nr][nc]==0){
                walls[0]++;
                thretended.add(nr * n + nc);
            }
            if(!visited[nr][nc] && isInfected[nr][nc]== 1){
                dfs(nr,nc,isInfected,visited,cells,thretended,walls,dire);
            }
        }

    }
}
