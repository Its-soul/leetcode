
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int num = operations[i][0];
            int newNum = operations[i][1];

            int idx = map.get(num);

            map.remove(num);
            map.put(newNum, idx);

            nums[idx] = newNum;
        }

        return nums;
    }
}
