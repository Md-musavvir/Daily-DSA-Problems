class Solution {
    public int[] rearrangeArray(int[] nums) {
        int res[]=new int[nums.length];
        int i=0;
        int j=0;
        int x=0;
        while(x<nums.length){
            while(nums[i]<0){
                i++;
            }
            while(nums[j]>0){
                j++;
            }
            res[x]=nums[i];
            x++;
            res[x]=nums[j];
            x++;
            i++;
            j++;
        }
        return res;
        
    }
}