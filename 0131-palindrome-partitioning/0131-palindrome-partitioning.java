class Solution {
    public boolean isPalidrome(String s){
        int n = s.length();
        if(n==1){
            return true;
        }
        int j=n-1;
        for(int i=0;i<n/2;i++){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            j--;
        }
        return true;
    } 
    public List<List<String>> partition(String s) {

        List<List<String>> res = new ArrayList<>();
        List<String> path = new ArrayList<>();

        func(0,s,path,res);
        return res;
    }
    public void func(int idx,String s, List<String>path,  List<List<String>>res){
        if(idx==s.length()){
            res.add(new ArrayList<>(path));
            return;
        }

        for(int i=idx; i<s.length();++i){
            if(isPalidrome(s.substring(idx,i+1))){
                path.add(s.substring(idx,i+1));
                func(i+1,s,path,res);
                path.remove(path.size()-1);
            }
        }
    }
}