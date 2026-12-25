class Solution {
    public void backtrack(int idx,int[] arr,int t,List<List<Integer>> ans,List<Integer> curr){
        if(idx==arr.length){
            if(t==0){
                ans.add(new ArrayList<>(curr));
            }
                return;
        }

        if(arr[idx] <= t){
            curr.add(arr[idx]);
            backtrack(idx,arr,t-arr[idx],ans,curr);
            curr.remove(curr.size()-1);
        }
        backtrack(idx+1,arr,t,ans,curr);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(0,candidates,target,ans,new ArrayList<>());
        return ans;

        
    }
}