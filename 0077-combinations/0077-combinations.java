class Solution {
    public void backtrack(int i, int n, int k, List<List<Integer>> ans,List<Integer> curr){
        
        if(curr.size()==k){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i>n){
            return;
        }

        curr.add(i);
        backtrack(i+1,n,k,ans,curr);
        curr.remove(curr.size()-1);

        backtrack(i+1,n,k,ans,curr);
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        
            backtrack(1,n,k,ans,new ArrayList<>());
        
        return new ArrayList<>(ans);
        
    }
}