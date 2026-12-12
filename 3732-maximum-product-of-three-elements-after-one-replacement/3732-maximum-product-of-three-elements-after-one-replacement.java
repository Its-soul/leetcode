class Solution {
    public long maxProduct(int[] nums) {
        int a = 0, b = 0;

        for (int n : nums) {
            int h = Math.abs(n);

            if (h > a) {
                b = a;
                a = h;
            } else if (h > b) {
                b = h;
            }
        }

        return (long) a * b * 100000;
    }
}