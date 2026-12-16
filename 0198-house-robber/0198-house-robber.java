class Solution {
    public int adj(int[] nums, int n,int []dp){
        if(n==0){
            return nums[0];
        }
        if(n<1){
            return 0;
        }
        if(dp[n]!=-1) return dp[n];

        int pick = nums[n]+adj(nums,n-2,dp);
        int notpick = 0+ adj(nums,n-1,dp);

        return dp[n]=Math.max(pick,notpick);
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length+1];
        Arrays.fill(dp,-1);
        return adj(nums, nums.length-1,dp);
        
    }
}