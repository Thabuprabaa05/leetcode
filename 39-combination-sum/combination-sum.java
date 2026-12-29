class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, 0, target, current, result);
        return result;
    }
        void backtrack(int[] candidates, int startIndex, int remaining, List<Integer> current, List<List<Integer>> result) {
          if(remaining == 0){
            result.add(new ArrayList<>(current));
            return;
          } 
          if(remaining < 0){
            return;
          } 
          for(int i = startIndex; i < candidates.length; i++){
            if(candidates[i] > remaining){
              break;
            }
          current.add(candidates[i]);
          backtrack(candidates, i , remaining - candidates[i], current, result);
          current.remove(current.size() - 1);
          }


        }
}