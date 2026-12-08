class Solution:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        n = len(nums)
        best_diff = float('inf')
        answer = 0

        for i in range(n):
            left_sum = 0
            left_count = 0
            for j in range(i + 1):
                left_sum += nums[j]
                left_count += 1

            right_sum = 0
            right_count = 0
            for j in range(i + 1, n):
                right_sum += nums[j]
                right_count += 1

            left_avg = left_sum // left_count
            right_avg = 0
            if right_count > 0:
                right_avg = right_sum // right_count

            diff = abs(left_avg - right_avg)
            if diff < best_diff:
                best_diff = diff
                answer = i

        return answer


if __name__ == "__main__":
    solution = Solution()
    print(solution.minimumAverageDifference([2, 5, 3, 9, 5, 3]))
    print(solution.minimumAverageDifference([0]))