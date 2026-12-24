class Solution {
    public int solve(int m, int n, int[][] obstacleGrid,int[][]dp){
        if(m>=0 && n>=0 && obstacleGrid[m][n]==1){
            return 0;
        }
        if(m==0 && n==0){
            return 1;
        }
        if(m<0 || n<0){
            return 0;
        }
        if(dp[m][n]!=-1){
            return dp[m][n];
        }

        int up = solve(m-1,n,obstacleGrid,dp);
        int left = solve(m,n-1,obstacleGrid,dp);
        return dp[m][n]=up+left;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length-1;
        int n = obstacleGrid[0].length-1;
        int[][] dp = new int[m+1][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(m,n,obstacleGrid,dp);
    }
}