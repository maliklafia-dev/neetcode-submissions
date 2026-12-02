class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sC = s.toCharArray();
        char[] tC = t.toCharArray();


        Arrays.sort(sC);
        Arrays.sort(tC);

        String sortedStringS = new String(sC);
        String sortedStringC = new String(tC);


        if(sortedStringS.equals(sortedStringC)) {
            return true;
        }
        return false;

    }
}