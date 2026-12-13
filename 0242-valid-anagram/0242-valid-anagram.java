class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch :s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char x:t.toCharArray()){
            int count=map.getOrDefault(x,0);
            if(count<=0) return false;
            map.put(x,count-1);
        }
        return true;
    }
}