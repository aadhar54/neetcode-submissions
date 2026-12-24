class Solution {
    public int evalRPN(String[] tokens) {
        
        List<Integer> operands = new ArrayList<>();
        for(int i = 0; i < tokens.length; i++){
            String s = tokens[i];

            if(Character.isDigit(s.charAt(s.length()-1))){
                operands.add(Integer.valueOf(s));
            }
            else{
                // stop and now calculate
                int ans = 0;
                int lastEl = operands.get(operands.size()-1);
                int secondLastEl = operands.get(operands.size()-2);

                if(s.equals("+")){
                    ans = secondLastEl + lastEl;
                }else if(s.equals("*")){
                    ans = secondLastEl * lastEl;
                }else if(s.equals("-")){
                   ans = secondLastEl - lastEl;
                }
                else if(s.equals("/")){
                    ans = secondLastEl / lastEl;
                }
                operands.remove(operands.size()-2);
                operands.remove(operands.size()-1);
                operands.add(ans);
            }
        }

        return operands.get(0);
    }
}
