class Solution {
    public int maximum69Number(int num) {
        String digits = String.valueOf(num);
        String ans = digits;
        for(int i = 0; i < digits.length(); i++){
            char ch = digits.charAt(i);
            int digit = ch - '0';

            if(digit != 9){
                ans = digits.substring(0, i)+ "9" + digits.substring(i+1);
                break;
            }
        }

        return Integer.valueOf(ans);
    }
}
