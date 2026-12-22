class Solution {
    public int longestPalindrome(String s) {

        int freq[] = new int[128];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            freq[ch]++;
        }

        int count = 0;
        for(int value : freq){
            if(value % 2 == 1){
                count++; // count how many characters are present in odd quantities
            }
        }

        // all even parts of those odd quanitites will be used to make palindrome
        // and max one odd is allowed to place in center

        if(count == 0 || count == 1){
            return s.length(); // all chars have even counts or at max one char has odd count
        }

        // count > 1

        int max_pal_len = s.length() - (count - 1);
        return max_pal_len;
    }
}