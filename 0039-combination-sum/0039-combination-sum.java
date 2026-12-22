class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int rem, int st, List<Integer> curr, List<List<Integer>> result){
        if(rem == 0){
            result.add(new ArrayList<>(curr));
            return;
        }

        for(int i=st; i<candidates.length; i++){
            if(candidates[i] > rem){
                break;
            }

            curr.add(candidates[i]);
            backtrack(candidates, rem - candidates[i], i, curr, result);
            curr.remove(curr.size()-1);
        }
    }
}