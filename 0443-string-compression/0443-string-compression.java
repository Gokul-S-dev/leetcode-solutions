class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int idx=0;
        for(int i=0;i<chars.length;){
            char ch = chars[i];
            int count=0;
            while(i<n && ch==chars[i]){
                count++;
                i++;
            }
            chars[idx++]=ch;
            if(count>1){
                String s = String.valueOf(count);
                for(char c:s.toCharArray()){
                    chars[idx++]=c;
                }
            }
        }
        return idx;
        
    }
}