class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0, target, candidates, new ArrayList<>(), res);
        return res;
    }
    private void backtrack(int index, int target, int[] candidates, List<Integer> curr, List<List<Integer>> res){
        if(target == 0){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0){
            return;
        }
        for(int i = index; i < candidates.length; i++){
            curr.add(candidates[i]);
            backtrack(i, target - candidates[i], candidates, curr, res);
            curr.remove(curr.size()-1);
        }
    }
}