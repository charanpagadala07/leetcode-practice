class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }

        int[] count = new int[26];
        int size = 0;

        for(int f: freq){
            if(f>0){
                count[size++] = f;
            }
        }

        Arrays.sort(count, 0, size);

        int deletions = 0;

        for(int i = 0; i<size-k;i++){
            deletions += count[i];
        }

        return deletions;
    }
}