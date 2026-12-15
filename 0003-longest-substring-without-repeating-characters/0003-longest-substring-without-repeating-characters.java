class Solution {
    public int lengthOfLongestSubstring(String s) {

        int[] last = new int[256];

        for (int i = 0; i < 256; i++) {
            last[i] = -1;
        }

        int l = 0;
        int r = 0;
        int maxlen = 0;

        while (r < s.length()) {

            char ch = s.charAt(r);

            if (last[ch] >= l) {
                l = last[ch] + 1;
            }

            int len = r - l + 1;
            maxlen = Math.max(len, maxlen);

            last[ch] = r;

            r++;
        }

        return maxlen;
    }
}