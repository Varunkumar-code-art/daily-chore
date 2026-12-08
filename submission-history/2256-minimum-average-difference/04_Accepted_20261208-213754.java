class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int answer = 0;
        long smallest = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i + 1] / (i + 1);
            long rightAvg = 0;
            if (i < n - 1) {
                rightAvg = (prefix[n] - prefix[i + 1]) / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < smallest) {
                smallest = diff;
                answer = i;
            }
        }

        return answer;
    }
}