class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum = 0;
        long rightSum = 0;

        for (int num : nums) {
            rightSum += num;
        }

        int answer = 0;
        long smallest = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];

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