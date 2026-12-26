class Solution {
    public int solve(int idx, int[] nums, int target){

        if(idx==nums.length){
            if(target==0){
                return 1;
            }
            return 0;
        }
        int add = solve(idx+1,nums,target-nums[idx]);
        int sub = solve(idx+1,nums,target+nums[idx]);

        return add+sub;
    }
    public int findTargetSumWays(int[] nums, int target) {
        return solve(0,nums,target);
        
    }
}