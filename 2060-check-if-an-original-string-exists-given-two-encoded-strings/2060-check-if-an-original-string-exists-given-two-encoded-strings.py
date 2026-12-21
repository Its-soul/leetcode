class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        n1, n2 = len(s1), len(s2)
        dp = {}

        def dfs(i, j, diff):
            if (i, j, diff) in dp:
                return dp[(i, j, diff)]

            if i == n1 and j == n2:
                return diff == 0

            if i < n1 and s1[i].isdigit() and diff <= 0:
                val = 0

                for k in range(i, min(i + 3, n1)):
                    if not s1[k].isdigit():
                        break

                    val = val * 10 + int(s1[k])

                    if dfs(k + 1, j, diff + val):
                        dp[(i, j, diff)] = True
                        return True

            elif j < n2 and s2[j].isdigit() and diff >= 0:
                val = 0

                for k in range(j, min(j + 3, n2)):
                    if not s2[k].isdigit():
                        break

                    val = val * 10 + int(s2[k])

                    if dfs(i, k + 1, diff - val):
                        dp[(i, j, diff)] = True
                        return True

            elif diff == 0:
                if i < n1 and j < n2 and s1[i] == s2[j]:
                    if dfs(i + 1, j + 1, 0):
                        dp[(i, j, diff)] = True
                        return True

            elif diff > 0:
                if j < n2:
                    if dfs(i, j + 1, diff - 1):
                        dp[(i, j, diff)] = True
                        return True

            elif diff < 0:
                if i < n1:
                    if dfs(i + 1, j, diff + 1):
                        dp[(i, j, diff)] = True
                        return True

            dp[(i, j, diff)] = False
            return False

        return dfs(0, 0, 0)
