class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;
        for(String word : words){
            boolean isInvalidWord = false;
            
            for(char ch : word.toCharArray()){
                if(allowed.indexOf(ch) == -1){
                    isInvalidWord = true;
                    break;
                }
            }

            if(!isInvalidWord){
                count++;
            }
        }

        return count;
    }
}