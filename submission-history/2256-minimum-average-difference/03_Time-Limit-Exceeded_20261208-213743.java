class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int answer = 0;
        long smallest = Long.MAX_VALUE;
        long leftSum = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long rightSum = 0;
            for (int j = i + 1; j < n; j++) {
                rightSum += nums[j];
            }

            long leftAvg = leftSum / (i + 1);
            long rightAvg = i < n - 1 ? rightSum / (n - i - 1) : 0;
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < smallest) {
                smallest = diff;
                answer = i;
            }
        }

        return answer;
    }
}