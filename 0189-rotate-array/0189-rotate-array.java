class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int l=k%n;
        int i=0;
        int j=n-1;
        while(i<j){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            i++;
            j--;
        }
        int x=0;
        int y=l-1;
        while(x<y){
            int temp=nums[x];
            nums[x]=nums[y];
            nums[y]=temp;
            x++;
            y--;
        }
        int a=l;
        int b=n-1;
        while(a<b){
            int temp=nums[a];
            nums[a]=nums[b];
            nums[b]=temp;
            a++;
            b--;
        }  
    }
}