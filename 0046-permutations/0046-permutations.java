class Solution {
    public void generatePermute(int[] nums, List<List<Integer>> ans,boolean []freq,List<Integer>curr){
        if(curr.size()==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!freq[i]){
                freq[i]=true;
                curr.add(nums[i]);
                generatePermute(nums,ans,freq,curr);
                curr.remove(curr.size()-1);
                freq[i]=false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean []freq=new boolean[nums.length];
        generatePermute(nums,ans,freq,new ArrayList<>());
        return ans;
        
    }
}