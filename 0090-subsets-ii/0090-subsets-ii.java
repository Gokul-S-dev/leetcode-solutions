class Solution {
    public void backtrack(int start, int[] nums, List<Integer> curr, List<List<Integer>> res){
        res.add(new ArrayList<>(curr));
        Set<Integer> usedAtThisLevel = new HashSet<>();
        for(int i= start;i<nums.length;i++){
            if(usedAtThisLevel.contains(nums[i])){
                continue;
            }
            usedAtThisLevel.add(nums[i]);
        
            curr.add(nums[i]);
             backtrack(i+1,nums,curr,res);
            curr.remove(curr.size()-1);

        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0,nums,new ArrayList<>(),res);
        return res;
    }
}