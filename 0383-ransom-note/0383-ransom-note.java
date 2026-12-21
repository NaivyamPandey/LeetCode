class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        
        int[] charMap = new int[26];
        for(int i = 0; i < magazine.length(); i++){
            int ch = magazine.charAt(i) - 'a';
            charMap[ch]++;
        }

        for(int i = 0; i < ransomNote.length(); i++){
            int ch = ransomNote.charAt(i) - 'a';
            if(charMap[ch] == 0) return false;
            charMap[ch]--;
        }

        return true;
    }
}