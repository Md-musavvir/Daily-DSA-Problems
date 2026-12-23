class Solution {
    public int maxProfit(int[] prices) {
        int res=0;
        int min=prices[0];
        for(int x:prices){
            if(x<min){
                min=x;
            }
            else{
                res=Math.max(res,x-min);
            }
        }
        return res;
    }
}