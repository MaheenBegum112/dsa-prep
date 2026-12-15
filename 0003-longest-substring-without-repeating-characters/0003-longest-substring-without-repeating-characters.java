import java.util.HashSet;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        int maxlen = 0;

        for (int i = 0; i < s.length(); i++) {

            HashSet<Character> set = new HashSet<>(256);
            int len = 0;

            for (int j = i; j < s.length(); j++) {

                if (set.contains(s.charAt(j))) {
                    break;
                }

                set.add(s.charAt(j));

                len = j - i + 1;
                maxlen = Math.max(len, maxlen);
            }
        }

        return maxlen;
    }
}