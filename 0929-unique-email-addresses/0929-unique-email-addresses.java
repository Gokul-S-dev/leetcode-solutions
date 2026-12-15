class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> st = new HashSet<>();
        for(int i=0;i<emails.length;i++){
            int j=0;
            StringBuilder ns = new StringBuilder();
            String s = emails[i];
            while(j<emails[i].length()){
                char ch = s.charAt(j);
                // reduce after +
                if(ch=='+'){
                    while(s.charAt(j)!='@'){
                        j++;
                    }
                    // break;
                }
                else if (ch == '@') {
                    ns.append(s.substring(j));
                    break;
                }
                // ignore the .
                else if(ch=='.'){
                    j++;
                    continue;
                }else{
                ns.append(ch);
                j++;
                }
            }
            st.add(ns.toString());
        }
        return st.size();
        
    }
}