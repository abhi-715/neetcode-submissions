class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> keyMap = new HashMap<>();
        for(String s : strs){
            int[] charCounts = new int[26];
            for(char ch : s.toCharArray()){
                charCounts[ch - 'a']++;
            }
            String key = Arrays.toString(charCounts);
            if(keyMap.containsKey(key)){
                keyMap.get(key).add(s);
            }else{
                keyMap.put(key, new ArrayList<>());
                keyMap.get(key).add(s);
            }
        }
        return new ArrayList(keyMap.values());
    }
}
