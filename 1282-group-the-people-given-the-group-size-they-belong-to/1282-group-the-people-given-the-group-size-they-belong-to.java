class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        
        List<List<Integer>> ansList = new ArrayList<>();

        Map<Integer, List<Integer>> map = new HashMap<>();

        for(int i = 0; i < groupSizes.length; i++){
            List<Integer> list;
            int key = groupSizes[i];
            if(map.containsKey(key)){
                list = map.get(key);
                if(list.size() == key){
                    ansList.add(list);
                    map.remove(key);
                    map.put(key, new ArrayList());
                    map.get(key).add(i);
                }
                else{
                    list.add(i);
                }
            }
            else{
                list = new ArrayList<>();
                list.add(i);
                map.put(key, list);
            }
        }
        for(Map.Entry<Integer, List<Integer>> entry : map.entrySet()){
            ansList.add(entry.getValue());
        }
        return ansList;
    }
}