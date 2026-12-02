class Solution {
    public List<Integer> findLonely(int[] nums) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i:nums){
            mp.put(i,mp.getOrDefault(i,0)+1);
        }
        List<Integer> ans = new ArrayList<>();
        for(int i:nums){
            if(mp.get(i)==1 && !mp.containsKey(i-1) && !mp.containsKey(i+1)){
                ans.add(i);
            }
        }
        return ans;
        
    }
}