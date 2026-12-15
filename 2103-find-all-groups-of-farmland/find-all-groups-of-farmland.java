class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i=0; i<m;i++){
            for(int j=0; j<n;j++){
                if(land[i][j] == 1){
                    int r =i;
                    int c =j;
                    while(r+1 < m && land[r+1][j] == 1) r++;
                    while(c+1 <n && land[i][c+1] == 1) c++;
                    ans.add(new int[]{i, j, r,c});
                    for(int k =i; k<=r;k++){
                        for(int l= j;l<=c;l++){
                            land[k][l] =0;
                        }
                    }
                }

            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}