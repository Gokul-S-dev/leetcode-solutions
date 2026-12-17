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
        if(nums.length == 1) return nums[0];
        int[] dp1 = new int[nums.length+1];
        int[] dp2 = new int[nums.length+1];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1); 
        int[] temp1=Arrays.copyOfRange(nums,1,nums.length);
        int[] temp2=Arrays.copyOfRange(nums,0,nums.length-1);
        int num1= adj(temp1, temp1.length-1,dp1);
        int num2= adj(temp2, temp2.length-1,dp2);
        
        return Math.max(num1,num2);


        
    }
}