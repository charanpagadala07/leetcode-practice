class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for(char ch: s.toCharArray()){
            int len = stack.length();

            if(len>0){
                char top = stack.charAt(len-1);
                if(Math.abs(ch-top)==1||Math.abs(ch-top)==25){
                    stack.deleteCharAt(len-1);
                    continue;
                }
            }

            stack.append(ch);
        }
        return  stack.toString();
    }
}