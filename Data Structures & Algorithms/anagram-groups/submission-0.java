class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> anagramMap = new HashMap<>();
        for(int i=0;i<strs.length;i++) {
            char[] sorted = strs[i].toCharArray();
            Arrays.sort(sorted);
            if(anagramMap.containsKey(new String(sorted))) {
                anagramMap.get(new String(sorted)).add(strs[i]);
            }
            else {
                anagramMap.put(new String(sorted),new ArrayList<>(List.of(strs[i])));
            }
        }
        return new ArrayList<>(anagramMap.values());
    }
}
