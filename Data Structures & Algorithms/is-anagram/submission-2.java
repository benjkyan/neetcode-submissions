class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] sCharArray = new int[26];
        int[] tCharArray = new int[26];

        for (char c : s.toCharArray()) {
            sCharArray[c - 'a']++;
        }
        
        for (char c : t.toCharArray()) {
            tCharArray[c - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (sCharArray[i] != tCharArray[i]) {
                return false;
            }
        }

        return true;


    }
}
