class Solution {
    public double findMaxAverage(int[] nums, int k) {
      int sum=0;
      int l=0;
      for(int i=0;i<k;i++){
        sum+=nums[i];
      }
      int res=sum;
      for(int i=k;i<nums.length;i++){
        sum-=nums[l];
        sum+=nums[i];
        l++;
        res=Math.max(sum,res);
      }
      return (double) res/k;
    }
}