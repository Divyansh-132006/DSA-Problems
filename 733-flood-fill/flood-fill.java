class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldColor = image[sr][sc];
        if (oldColor == color) return image; 
        int m = image.length; 
        int n = image[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

        image[sr][sc] = color;
        q.offer(new int[]{sr, sc});

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            for (int[] d : directions) {
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && image[nr][nc] == oldColor) {
                    image[nr][nc] = color;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        return image;
    }
}   