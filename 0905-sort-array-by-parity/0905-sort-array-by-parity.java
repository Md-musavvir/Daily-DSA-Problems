class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int i=0;
        int j=1;
        while(i<nums.length && j<nums.length){
            if(nums[i]%2==0){
                i++;
            }
            else {
                while (j < nums.length && (j <= i || nums[j] % 2 != 0)) {
                    j++;
                }
                if(j<nums.length){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                    i++;
                    j++;
                    
                }
            }
        }
        return nums;
    }
}