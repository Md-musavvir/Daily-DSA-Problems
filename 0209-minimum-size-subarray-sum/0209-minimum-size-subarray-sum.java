class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int s=0;
        int res=Integer.MAX_VALUE;
        int l=0;
        for(int r=0;r<nums.length;r++){
            s+=nums[r];
            while(s>=target){
                res=Math.min(res,r-l+1);
                s-=nums[l];
                l++;
            }
        }
        if(res==Integer.MAX_VALUE){
            return 0;
        }
        return res;
    }
}