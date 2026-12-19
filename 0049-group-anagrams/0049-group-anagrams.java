class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res= new ArrayList<>();
        Map<String,List<String>> map= new HashMap<>();
        for(String x:strs){
            char i []=x.toCharArray();
            Arrays.sort(i);
            String j=new String(i);
            if(!map.containsKey(j)){
                map.put(j, new ArrayList<>());
            }
            map.get(j).add(x);
        }
        for(Map.Entry<String,List<String>> entry : map.entrySet()){
            res.add(entry.getValue());
        }
        return res;
    }
}