class Solution {
    public int solve(int i, int j,int[][] mat,int[][] dp){
        int m = mat.length;
        if(j<0 || j>=m) return Integer.MAX_VALUE;

        if(i==0) return mat[0][j];
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }

        int s =  solve(i-1,j,mat,dp);
        int ld = solve(i-1,j-1,mat,dp);
        int rd = solve(i-1,j+1,mat,dp);

        return dp[i][j] = mat[i][j] + Math.min(s,Math.min(ld,rd));
    }
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int mini = Integer.MAX_VALUE;
        int[][] dp = new int[n][n];
        for(int[] rows:dp){
            Arrays.fill(rows,Integer.MAX_VALUE);
        }
        for(int j=0;j<n;j++){
        mini = Math.min(mini,solve(n-1,j,matrix,dp));
        }
        return mini; 
    }
}