class Solution {
    public int solve(int m,int n, int[][] grid,int dp[][]){
        if(m==0 && n==0){
            return grid[m][n];
        }
        if(m<0 || n<0){
            return (int) 1e9;
        }
        if(dp[m][n]!=-1){
            return dp[m][n];
        }
        int up = grid[m][n]+solve(m-1,n,grid,dp);
        int left = grid[m][n]+solve(m,n-1,grid,dp);
        return dp[m][n] = Math.min(up,left);
    }
    public int minPathSum(int[][] grid) {
        int m = grid.length-1;
        int n = grid[0].length-1;
        int [][]dp = new int[m+1][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(m,n,grid,dp);
        
    }
}