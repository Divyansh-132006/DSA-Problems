class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
         int[][] dis = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dis[i], -1);
        }
        Queue<int []> q = new LinkedList<>();
        for(int i=0; i<n;i++){
            for(int j =0; j<m;j++){
                if(grid[i][j] == 1){
                   q.offer(new int[]{i,j});
                   dis[i][j] = 0;
                }
            }
        }
        int dx[] = {-1,1,0,0};
        int dy[] = {0,0,-1,1};
        while(!q.isEmpty()){
            int []node = q.poll();
            int x = node[0];
            int y = node[1];
            for(int k =0; k<4;k++){
                int ni = x + dx[k];
                int nj = y + dy[k];
                if(ni >= 0 && ni <n && nj>=0 && nj <m && dis[ni][nj] == -1){
                    dis[ni][nj] = dis[x][y] +1;
                    q.offer(new int[]{ni, nj});
                }
            }
        }
        int maxdis =-1;
        for(int i =0; i<n;i++){
            for(int j =0; j<m;j++){
                maxdis = Math.max(maxdis, dis[i][j]);
            }
        }
                int sum =0;
         for(int i =0; i<n;i++){
              for(int j =0; j<m;j++){
               if(grid[i][j] == 1){
                sum ++;
               }
               if(sum == (n*m)) return -1;
            }
        }
        return maxdis;
    }
}