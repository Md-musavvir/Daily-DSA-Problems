class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> res=new ArrayList<>();
        int [] new_int=intervals[0];
        res.add(new_int);
        for(int []interval:intervals){
            if(interval[0]<=new_int[1]){
                new_int[1]=Math.max(new_int[1],interval[1]);
            }
            else{
                new_int=interval;
                res.add(new_int);
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}