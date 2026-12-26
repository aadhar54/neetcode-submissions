// A needs to be iso with B , B needs to be iso with A

class Solution {
    public boolean isIsomorphic(String s, String t) {
        return checkIso(s, t) && checkIso(t, s);
    }

    public boolean checkIso(String s1, String s2) {

        Map<Character, Character> map = new HashMap<>();

        for(int i = 0; i < s1.length(); i++){
            char s1Char = s1.charAt(i);
            char s2Char = s2.charAt(i);

            if(map.containsKey(s1Char) && map.get(s1Char) != s2Char){
                return false;
            }

            map.put(s1Char, s2Char);
        }

        return true;
    }
}