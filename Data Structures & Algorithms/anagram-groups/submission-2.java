
public class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> hm = new HashMap<>();
        
        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a'] += 1;
            }
            String l = Arrays.toString(count); 
            if (hm.containsKey(l)) {
                hm.get(l).add(s);
            } else {
                hm.put(l, new ArrayList<>(List.of(s)));
            }
        }
        return new ArrayList<>(hm.values());
    }
}