class Solution {
    public String removeDuplicates(String s) {
        StringBuilder res = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            char curr = s.charAt(i);

            if(res.length() > 0 && res.charAt(res.length()-1) == curr){

                // remove last char from res
                res.deleteCharAt(res.length()-1);

                // discard curr
            }else{
                res.append(curr);
            }
        }

        return res.toString();
    }
}