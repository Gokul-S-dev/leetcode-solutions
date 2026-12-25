class Solution {
    public void backtrack(int idx,int[] arr, int t, List<List<Integer>>ans, List<Integer> curr){
        if(idx==arr.length){
            if(t==0){
                ans.add(new ArrayList<>(curr));
            }
            return;
        }

        if(arr[idx] <= t){
            curr.add(arr[idx]);
             backtrack(idx+1,arr,t-arr[idx],ans,curr);
             curr.remove(curr.size()-1);
        }
        int nextIdx = idx+1;
        while(nextIdx <arr.length && arr[idx] == arr[nextIdx]){
            nextIdx++;
        }
        backtrack(nextIdx,arr,t,ans,curr);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(0,candidates,target,ans, new ArrayList<>());
        return ans;
        
    }
}