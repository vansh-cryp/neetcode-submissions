class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 0){
                    q.offer(new int[]{i,j});
                }
            }
        }

        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty()){
            int[] cur = q.poll();

            for(int[] d : dir){
                int r = cur[0] + d[0];
                int c = cur[1] + d[1];

                if(r < 0 || c < 0 || r >= n || c >= m || grid[r][c] != Integer.MAX_VALUE){
                    continue;
                }

                grid[r][c] = grid[cur[0]][cur[1]] + 1;
                q.offer(new int[]{r,c});
            }
        }
    }
}