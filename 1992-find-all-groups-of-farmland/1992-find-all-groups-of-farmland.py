class Solution:
    def findFarmland(self, land: list[list[int]]) -> list[list[int]]:
        m, n = len(land), len(land[0])
        def dfs(i, j):
            land[i][j] = 0
            res = [i, j]
            for ni, nj in ((i+1,j), (i,j+1)):
                if ni<m and nj<n and land[ni][nj]==1:
                    res = max(res, dfs(ni, nj))
            return res
            
        ans = []
        for i in range(m):
            for j in range(n):
                if land[i][j]==1:
                    ans.append([i, j]+dfs(i, j))
        return ans