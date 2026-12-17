class Solution {
    public int largestAltitude(int[] gain) {
        int res=Integer.MIN_VALUE;
        int l=0;
        for(int x:gain){
            res=Math.max(res,l);
            l+=x;
            
        }
        res=Math.max(res,l);
        return res;
    }
}