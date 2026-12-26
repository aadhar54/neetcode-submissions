// A needs to be iso with B , B needs to be iso with A

class Solution {
    public boolean isIsomorphic(String s, String t) {
        return checkIso(s, t);
    }

    public boolean checkIso(String s1, String s2) {

        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        for(int i = 0; i < s1.length(); i++){
            char s1Char = s1.charAt(i);
            char s2Char = s2.charAt(i);

            if(map1.containsKey(s1Char) && map1.get(s1Char) != s2Char){
                return false;
            }

            if(map2.containsKey(s2Char) && map2.get(s2Char) != s1Char){
                return false;
            }

            map1.put(s1Char, s2Char);
            map2.put(s2Char, s1Char);
        }

        return true;
    }
}