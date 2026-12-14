class Solution {
    public int countPyramids(int[][] grid) {
        int n = grid.length, m = grid[0].length;

        int[][] dp = new int[n][m];
        int ans = 0;

        //upright pyramids
        for(int i = n - 1 ; i >= 0 ; i--){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 0){
                    dp[i][j] = -1;
                }
                else if(i == n - 1 || j == m - 1 || j == 0){
                    dp[i][j] = 0;
                }
                else{
                    dp[i][j] = Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1])) + 1;

                    ans += dp[i][j];
                }
            }
        }

        //inverse pyramids
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 0){
                    dp[i][j] = -1;
                }
                else if(i == 0 || j == 0 || j == m - 1){
                    dp[i][j] = 0;
                }
                else{
                    dp[i][j] = Math.min(Math.min(dp[i - 1][j - 1], dp[i - 1][j]), dp[i - 1][j + 1]) + 1;

                    ans += dp[i][j];
                }
            }
        }

        return ans;
    }
}