# class Solution(object):
#     def minimumAverageDifference(self, nums):
#         idx = 0
#         avg = float('inf')
#         n = len(nums)

#         for i in range(n):
#             left = sum(nums[:i+1]) // (i+1)

#             if i == n-1:
#                 right = 0
#             else:
#                 right = sum(nums[i+1:]) // (n-i-1)
#             cavg = abs(left - right)

#             if cavg < avg:
#                 avg = cavg
#                 idx = i

#         return idx


class Solution(object):
    def minimumAverageDifference(self, nums):
        n = len(nums)
        total = sum(nums)
        left_sum = 0

        min_diff = float('inf')
        idx = 0

        for i in range(n):
            left_sum += nums[i]
            left_avg = left_sum // (i + 1)

            right_avg = 0 if i == n - 1 else (total - left_sum) // (n - i - 1)

            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                idx = i

        return idx