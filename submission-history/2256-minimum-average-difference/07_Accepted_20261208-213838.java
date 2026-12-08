class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long left = 0;
        long smallest = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < n - 1; i++) {
            left += nums[i];
            long diff = left / (i + 1) - (total - left) / (n - i - 1);
            if (diff < 0) {
                diff = -diff;
            }
            if (diff < smallest) {
                smallest = diff;
                answer = i;
                if (diff == 0) {
                    return i;
                }
            }
        }

        return total / n < smallest ? n - 1 : answer;
    }
}