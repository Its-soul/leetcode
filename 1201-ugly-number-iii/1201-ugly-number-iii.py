class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        low = 1
        high = 2 * 10**9

        ab = math.lcm(a, b)
        bc = math.lcm(b, c)
        ac = math.lcm(a, c)
        abc = math.lcm(a, b, c)

        while low <= high:
            mid = (low + high) // 2

            count = (mid // a) + (mid // b) + (mid // c)
            count -= (mid // ab) + (mid // bc) + (mid // ac)
            count += mid // abc

            if count >= n:
                high = mid - 1
            else:
                low = mid + 1

        return low