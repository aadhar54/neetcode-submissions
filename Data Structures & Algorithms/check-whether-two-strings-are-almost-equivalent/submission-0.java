class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {

        int freq[] = new int[26];

        for(int i = 0; i < word1.length(); i++){
            char ch_word1 = word1.charAt(i);
            char ch_word2 = word2.charAt(i);

            freq[ch_word1 - 'a']++;
            freq[ch_word2 - 'a']--;
        }

        for(int value : freq){
            if(Math.abs(value) > 3){
                return false;
            }
        }

        return true;
    }
}
