class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> ans = new ArrayList<>();
        for(String word: words){
            if(matches(word,pattern)){
                ans.add(word);
            }
        }
        return ans;
    }
    public boolean matches(String word, String pattern){
        if(word.length()!=pattern.length()){
            return false;
        }

        char []pToW = new char[26];
        char []wToP = new char[26];
        for(int i=0;i<pattern.length();i++){
            char p=pattern.charAt(i);
            char w=word.charAt(i);

            if(pToW[p-'a']==0){
                pToW[p-'a']=w;
            }else if(pToW[p-'a']!=w){
                return false;
            }

            if(wToP[w-'a']==0){
                wToP[w-'a']=p;
            }else if(wToP[w-'a']!=p){
                return false;
            }
        }
        return true;
    }
}