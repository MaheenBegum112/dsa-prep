class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] count=new int[26];
        int[] count1=new int[26];
        
        for(int i=0;i<ransomNote.length();i++){
            int index=ransomNote.charAt(i)-'a';
            count[index]++;
        }
        for(int i=0;i<magazine.length();i++){
            int index1=magazine.charAt(i)-'a';
            count1[index1]++;
        }
        for (int i = 0; i < 26; i++) {
            if (count[i] > count1[i]) {
                return false;
            }
        }

        return true;

    }
}