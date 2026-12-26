class Solution {
    public void backtrack(int i,int k,int n,List<List<Integer>> ans, List<Integer> curr){
        if(curr.size()==k){
            if(n==0){
            ans.add(new ArrayList<>(curr));
            }
            return;
        }
        if (i > 9 || n <= 0) {
            return;
        }
        
            curr.add(i);
            backtrack(i+1,k,n-i,ans,curr);
            curr.remove(curr.size()-1);
            backtrack(i+1,k,n,ans,curr);
     
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(1,k,n,ans,new ArrayList<>());
        return ans;
        
    }
}