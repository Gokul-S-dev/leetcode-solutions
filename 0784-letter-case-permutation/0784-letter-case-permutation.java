class Solution {
    public List<String> letterCasePermutation(String s) {
        LinkedList<String> ans = new LinkedList<>();
        int n = s.length();
        ans.add(s);

        for(int i = n-1; i>=0;i--){
            char c = s.charAt(i);
            if(Character.isLetter(c)){
                int size = ans.size();
                while(size-- > 0){
                    String s1 = ans.poll();
                    String left = s1.substring(0,i);
                    String right = s1.substring(i+1,n);
                    ans.add(left+Character.toLowerCase(c)+right);
                    ans.add(left+Character.toUpperCase(c)+right);

                }
            }
        }
        return ans;
        
    }
}