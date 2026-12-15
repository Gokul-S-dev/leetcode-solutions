class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        int cnt=0;
        for(char ch:s.toCharArray()){
            if(ch==')'){
                cnt--;
            }
            if(cnt!=0){
                ans.append(ch);
            }
            if(ch=='('){
                cnt++;
            }
        }
        return ans.toString();
        
    }
}