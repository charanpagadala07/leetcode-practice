class Solution {
    String[] map = {"", "", "abc", "def","ghi", "jkl", "mno","pqrs", "tuv", "wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if(digits.length()==0){
            return result;
        }

        backtrack(digits, 0, new StringBuilder(), result);

        return result;
    }

    public void backtrack(String digits, int index, StringBuilder current, List<String> result){

        if(digits.length()==index){
            result.add(current.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';
        String letters = map[digit];

        for(int i = 0; i<letters.length();i++){
            current.append(letters.charAt(i));
            backtrack(digits, index+1, current, result);
            current.deleteCharAt(current.length()-1);
        }
    }
}