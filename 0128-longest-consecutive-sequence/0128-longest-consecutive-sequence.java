class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Map<Integer,Boolean> map= new HashMap<>();
        for(int x:nums){
            map.put(x,false);
        }
        int res=1;
        for(int x:nums){
            map.put(x,true);
            int curr=1;
            int next=x+1;
            while(map.containsKey(next) && map.get(next)==false){
                curr++;
                map.put(next,true);
                next++;
            }
            int prev=x-1;
            while(map.containsKey(prev) && map.get(prev)==false){
                curr++;
                map.put(prev,true);
                prev--;
            }
            res=Math.max(res,curr);
        }
        return res;
    }
}