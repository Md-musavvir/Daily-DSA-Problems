class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int a[]=new int[26];
        int b[]=new int[26];
        List<Integer> res=new ArrayList<>();
        if(s.length()<p.length()) return res;
        for(char x:p.toCharArray()){
            a[x-'a']++;
        }
        for(int i=0;i<p.length();i++){
            b[s.charAt(i)-'a']++;
        }
        int l=0;
        for(int r=p.length();r<s.length();r++){
            if(isAna(a,b)){
                res.add(l);
            }
            b[s.charAt(l)-'a']--;
            l++;
            b[s.charAt(r)-'a']++;
        }
        if(isAna(a,b)){
            res.add(l);
        }
        return res;
    }
    private boolean isAna(int a[], int b[]){
        for(int i=0;i<26;i++){
            if(a[i]!=b[i]){
                return false;
            }
        }
        return true;
    }

}