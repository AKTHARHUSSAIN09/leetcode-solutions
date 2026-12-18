class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> list = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(0, nums);
        return ans;
    }
    void backtrack(int index, int[] nums) {
        if (index == nums.length) {
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        backtrack(index + 1, nums);
        list.remove(list.size() - 1);
        backtrack(index + 1, nums);
    }
}