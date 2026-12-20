class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        int res[]= new int[k];
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        List<Map.Entry<Integer,Integer>> l=new ArrayList<>(map.entrySet());
        l.sort((a,b)->b.getValue()-a.getValue());
        for(int i=0;i<k;i++){
            res[i]=l.get(i).getKey();
        }
        return res;
    }
}