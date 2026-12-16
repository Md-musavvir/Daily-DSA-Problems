class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int s=0;
        int res=0;
        int l=0;
        int r=tokens.length-1;
        Arrays.sort(tokens);
        while(l<=r){
            if(power>=tokens[l]){
                s++;
                power-=tokens[l];
                l++;
                res=Math.max(res,s);
            }
            else if(s>0){
                power+=tokens[r];
                s--;
                r--;
            }
            else{
                break;
            }
        }
        return res;
        
    }
}