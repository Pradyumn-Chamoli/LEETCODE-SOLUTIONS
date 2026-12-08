class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];

        prefixSum[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        long minDiff = Long.MAX_VALUE;
        int minIdx = 0;

        for (int i = 0; i < n; i++) {
            long beforeAvg = prefixSum[i] / (i + 1);
            long afterAvg = 0;

            if (i != n - 1) {
                long afterSum = prefixSum[n - 1] - prefixSum[i];
                afterAvg = afterSum / (n - i - 1);
            }

            long avgDiff = Math.abs(beforeAvg - afterAvg);

            if (avgDiff < minDiff) {
                minDiff = avgDiff;
                minIdx = i;
            }
        }

        return minIdx;
    }
}