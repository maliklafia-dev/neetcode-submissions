class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> frequencyMap1 = new HashMap<>();
        HashMap<Character, Integer> frequencyMap2 = new HashMap<>();

        for(Character c : s.toCharArray()) {
            frequencyMap1.put(c, frequencyMap1.getOrDefault(c, 0) + 1);
        }

        for(Character c : t.toCharArray()) {
            frequencyMap2.put(c, frequencyMap2.getOrDefault(c, 0) + 1);
        }

       for(Character key : frequencyMap1.keySet()) {
            if(!frequencyMap1.get(key).equals(frequencyMap2.getOrDefault(key, 0))) {
                return false;
            }
       }
        
        return true;
    }
}