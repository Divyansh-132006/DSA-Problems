class Solution {
    int fxn(int[][] grid, int i, int j){
        int n = grid.length;
        int m = grid[0].length;
        if(i<0 || j< 0 || i>= n || j>=m || grid[i][j] == 0) return 0;
        grid[i][j] =0;
        int area =1;
        area += fxn(grid, i+1, j);
        area += fxn(grid, i-1, j);
        area += fxn(grid, i, j+1);
        area += fxn(grid, i, j-1);
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int totalarea = 0;
        for(int i =0; i<n;i++){
            for(int j =0; j<m;j++){
                if(grid[i][j] == 1){
               int area = fxn(grid, i, j);
               totalarea = Math.max(totalarea, area);
                }
            }
        }
        return totalarea;
    }

}