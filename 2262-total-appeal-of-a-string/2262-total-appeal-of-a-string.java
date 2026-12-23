class Solution {
    public long appealSum(String s) {
        long total = 0;
        int[] lastSeen = new int[26];
        for(int i = 0; i < lastSeen.length;i++){
            lastSeen[i] = -1;
        }
        for(int i =0; i<s.length();i++){
            int idx = s.charAt(i)-'a';
            long left = i - lastSeen[idx];
            long right = s.length() - i;
            total += left * right;
            lastSeen[idx] = i;
        }

        return total;
    }

}