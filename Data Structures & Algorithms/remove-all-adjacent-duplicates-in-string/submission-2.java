class Solution {
    public String removeDuplicates(String s) {
        String res = Character.toString(s.charAt(0));

        for(int i = 1; i < s.length(); i++){
            char curr = s.charAt(i);

            if(res.length() > 0 && res.charAt(res.length()-1) == curr){
                // remove last char from res
                res = res.substring(0, res.length()-1);
                // discard curr
            }else{
                res+= curr;
            }
        }

        return res;
    }
}
