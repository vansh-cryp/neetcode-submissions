class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ans = new HashMap<>();
        
        
        for(String s : strs) {
            char[] chars = s.toCharArray(); // step 1 : creating char array
            Arrays.sort(chars); // step 2 : sorting char array
            String key = new String(chars); // step 3 : converting sorted array to string

            if(!ans.containsKey(key)) {
                ans.put(key, new ArrayList<>()); // step 4 : if not exist then create
            }

            ans.get(key).add(s); // step 5 : ans.get return  arraylist and then add "s" in it
        }

        return new ArrayList<>(ans.values());
    }
}