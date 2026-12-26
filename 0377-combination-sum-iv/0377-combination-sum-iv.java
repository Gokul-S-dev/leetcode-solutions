class Solution {
    public int backtrack(int[] nums, int t,int[] dp){
        if(t==0){
            return 1;
        }
        if( t<0){
            return 0;
        }
        if(dp[t]!=-1){
            return dp[t];
        }

        int count=0;
        for(int i=0;i<nums.length;i++){
            count+=backtrack(nums,t-nums[i],dp);
        }
        return dp[t]=count;
    }
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target+1];
        Arrays.fill(dp,-1);
        
        return backtrack(nums,target,dp);
        
    }
}