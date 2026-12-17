class Solution {

    public int getLongestArithmetic(int[] nums) {
        int maxLen = 2;
        int diff = nums[1] - nums[0];
        int n = nums.length;

        int l = 0;

        for (int r = 2; r < n; r++) {
            int curDiff = nums[r] - nums[r - 1];

            if (curDiff == diff) {
                maxLen = Math.max(maxLen, r - l + 1);
                continue;
            }

            int preR = r - 1;
            int tempR = r;

            int cur = nums[r - 1] + diff;

            while (tempR + 1 < n && nums[tempR + 1] - cur == diff) {
                cur = nums[tempR + 1];
                tempR++;
            }

            maxLen = Math.max(maxLen, tempR - l + 1);

            diff = curDiff;
            l = preR;
        }

        return maxLen;
    }

    public int longestArithmetic(int[] nums) {
        int maxLen = getLongestArithmetic(nums);

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }

        return Math.max(maxLen, getLongestArithmetic(nums));
    }
}