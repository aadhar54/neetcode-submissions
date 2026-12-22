class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> freqMap = new HashMap<>();

        for(char c: text.toCharArray()){
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        int count = 0;
        while(getOneBalloon(freqMap) == true){
            count++;
        }
        return count;
    }

    private boolean getOneBalloon(Map<Character, Integer> freqMap){
        String x = "balloon";
        for(char c : x.toCharArray()){
            if(freqMap.get(c) != null){
                freqMap.put(c, freqMap.get(c) - 1);

                if(freqMap.get(c) == 0){
                    freqMap.remove(c);
                }
            }
            else{
                return false;
            }
        }

        return true;
    }
}