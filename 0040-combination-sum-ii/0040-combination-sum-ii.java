class Solution {
    public void backtrack(int idx,int[] arr, int t, List<List<Integer>>ans, List<Integer> curr){
      
            if(t==0){
                ans.add(new ArrayList<>(curr));
                return;
            }
           
    
        for(int i=idx;i<arr.length;i++){
        if(i > idx && arr[i]==arr[i-1]) continue;
        if(arr[idx] >t) break;
            curr.add(arr[i]);
             backtrack(i+1,arr,t-arr[i],ans,curr);
             curr.remove(curr.size()-1);
        }
        
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(0,candidates,target,ans, new ArrayList<>());
        return ans;
        
    }
}