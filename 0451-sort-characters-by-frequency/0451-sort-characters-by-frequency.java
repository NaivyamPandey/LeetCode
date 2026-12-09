class Solution {
    public String frequencySort(String s) {

        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Map.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());
        StringBuilder sb = new StringBuilder();
        list.sort(
                Map.Entry.<Character, Integer>comparingByValue()
                        .reversed());

        for (Map.Entry<Character, Integer> entry : list) {
            int cnt = entry.getValue();
            while (cnt > 0) {
                sb.append(entry.getKey());
                cnt--;
            }
        }
        return sb.toString();
    }
}