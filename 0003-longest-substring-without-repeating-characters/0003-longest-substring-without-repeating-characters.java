class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seen=new HashSet<>();
        int res=0;
        int l=0;
        for(int r=0;r<s.length();r++){
            while(seen.contains(s.charAt(r))){
                seen.remove(s.charAt(l));
                l++;
            }
            res=Math.max(res,r-l+1);
            seen.add(s.charAt(r));
        }
        return res;
    }
}