class Solution {
    public int partitionString(String s) {
        int n= s.length();
        char[] ch = s.toCharArray();
        int count=0;
        HashSet<Character> st= new HashSet<>();
        for(int i=0;i<n;i++){
            if(st.contains(ch[i])){
                st.clear();
                count++;
            }
            st.add(ch[i]);
        }
        count++;
        return count;
        
    }
}