class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int a[]=new int[26];
        int b[]=new int[26];
        for(char i:s.toCharArray()){
            a[i-'a']++;
        }
        for(char j:t.toCharArray()){
            b[j-'a']++;
        }
        for(int i=0;i<26;i++){
            if(a[i]!=b[i]){
                return false;
            }
        }
        return true;
    }
}