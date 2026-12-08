class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long left = 0;
        long smallest = Long.MAX_VALUE;
        int answer = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            left += nums[i];
            long right = (total - left) / Math.max(n - i - 1, 1);
            long diff = Math.abs(left / (i + 1) - right);

            if (diff < smallest) {
                smallest = diff;
                answer = i;
            }
        }

        return answer;
    }
}