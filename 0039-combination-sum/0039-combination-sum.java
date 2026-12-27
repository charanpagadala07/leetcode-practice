class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        
        solve(candidates, target, 0, new ArrayList<>(), result);

        return result;
    }

    public void solve(int[] arr, int target, int index, List<Integer> current,List<List<Integer>> result ){

        if(target==0){
            result.add(new ArrayList<>(current));
            return;
        }
        if(index>=arr.length || target<0){
            return;
        }

        current.add(arr[index]);

        solve(arr, target - arr[index], index, current, result);

        current.remove(current.size() -1);

        solve(arr, target, index+1, current, result);
    }
}