class Solution {
    int m, n;
    int[][] dp1, dp2;

    public int countPyramids(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        dp1 = new int[m][n];
        dp2 = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp1[i][j] = -1;
                dp2[i][j] = -1;
            }
        }

        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    ans += solveDown(grid, i, j) - 1;
                    ans += solveUp(grid, i, j) - 1;
                }
            }
        }

        return ans;
    }

    public int solveDown(int[][] grid, int i, int j) {
        if (i >= m || j < 0 || j >= n || grid[i][j] == 0) {
            return 0;
        }

        if (i == m - 1) {
            return 1;
        }

        if (dp1[i][j] != -1) {
            return dp1[i][j];
        }

        int left = solveDown(grid, i + 1, j - 1);
        int middle = solveDown(grid, i + 1, j);
        int right = solveDown(grid, i + 1, j + 1);

        dp1[i][j] = 1 + Math.min(left, Math.min(middle, right));

        return dp1[i][j];
    }

    public int solveUp(int[][] grid, int i, int j) {
        if (i < 0 || j < 0 || j >= n || grid[i][j] == 0) {
            return 0;
        }

        if (i == 0) {
            return 1;
        }

        if (dp2[i][j] != -1) {
            return dp2[i][j];
        }

        int left = solveUp(grid, i - 1, j - 1);
        int middle = solveUp(grid, i - 1, j);
        int right = solveUp(grid, i - 1, j + 1);

        dp2[i][j] = 1 + Math.min(left, Math.min(middle, right));

        return dp2[i][j];
    }
}
