class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if(magazine.length()<ransomNote.length()) return false;
        int[] alpha=new int[26];
        for(char x:magazine.toCharArray()){
            alpha[x-'a']++;
        }
        for(char c:ransomNote.toCharArray()){
            if(alpha[c-'a']==0) return false;
            alpha[c-'a']--;
        }
        return true;
    }
}