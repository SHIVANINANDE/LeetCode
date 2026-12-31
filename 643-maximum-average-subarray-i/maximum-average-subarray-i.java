class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i = 0;
        int j = 0;
        double sum = 0;
        double maxSum = Double.NEGATIVE_INFINITY;

        while (j < nums.length) {
            sum += nums[j];

            if (j - i + 1 > k) {
                sum -= nums[i];
                i++;
            }

            if (j - i + 1 == k) {
                maxSum = Math.max(sum, maxSum);
            }

            j++;
        }

        return maxSum / k;
    }
}