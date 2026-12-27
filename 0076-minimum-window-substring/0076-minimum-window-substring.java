class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) 
            return "";

        int[] freq = new int[256];

     
        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0;
        int cnt = 0;

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);

           
            if (freq[c] > 0) {
                cnt++;
            }

            freq[c]--;

    
            while (cnt == t.length()) {

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);

                freq[leftChar]++;

            
                if (freq[leftChar] > 0) {
                    cnt--;
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}