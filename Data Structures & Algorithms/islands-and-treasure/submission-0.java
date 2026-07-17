class Solution {

    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 0){
                    dfs(grid, i, j, 0);
                }
            }
        }
    }

    private void dfs(int[][] grid, int r, int c, int dist){

        if(r < 0 || c < 0 || r >= grid.length || c >= grid[0].length){
            return;
        }

        if(grid[r][c] < dist){
            return;
        }

        grid[r][c] = dist;

        dfs(grid, r+1, c, dist+1);
        dfs(grid, r-1, c, dist+1);
        dfs(grid, r, c+1, dist+1);
        dfs(grid, r, c-1, dist+1);
    }
}