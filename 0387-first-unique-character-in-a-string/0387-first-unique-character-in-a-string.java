class Solution {
    public int firstUniqChar(String s) {

        int[] charMap = new int[26];

        for(int i = 0; i < s.length(); i++){
            int ch = s.charAt(i) - 'a';
            charMap[ch]++;
        }

        for(int i = 0; i < s.length(); i++){
            int ch = s.charAt(i) - 'a';
            if(charMap[ch] == 1) return i;
        }

        return -1;
    }
}