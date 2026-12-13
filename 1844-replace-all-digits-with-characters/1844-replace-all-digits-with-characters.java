class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s.length());

        for(int i = 0; i<s.length(); i+=2){
            char c = s.charAt(i);
            sb.append(c);

            if(i+1<s.length()){
                int shiftAmount = s.charAt(i+1) - '0';
                sb.append(shift(c, shiftAmount));
            }
        }
        return sb.toString();
    }

    public char shift(char c, int x){
        return (char) (c+x);
    }
}