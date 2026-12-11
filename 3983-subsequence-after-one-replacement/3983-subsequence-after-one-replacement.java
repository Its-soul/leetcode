// class Solution {
//     int n, m;
//     Boolean[][][] dp;

//     public boolean canMakeSubsequence(String s, String t) {
//         n = s.length();
//         m = t.length();
//         dp = new Boolean[n + 1][m + 1][2];

//         return solve(s, t, 0, 0, 1);
//     }

//     public boolean solve(String s, String t, int i, int j, int k) {
//         if (i == n) return true;
//         if (j == m) return false;
//         if (n - i > m - j) return false;
//         if (dp[i][j][k] != null) {
//             return dp[i][j][k];
//         }
//         boolean ans = false;
//         if (s.charAt(i) == t.charAt(j)) {
//             ans = solve(s, t, i + 1, j + 1, k);
//         } 
//         else {
//             ans = solve(s, t, i, j + 1, k);

//             if (k > 0) {
//                 ans = ans || solve(s, t, i + 1, j + 1, k - 1);
//             }
//         }
//         dp[i][j][k] = ans;

//         return ans;
//     }
// }



class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        left[0] = -1;

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m;
            } else {
                left[i + 1] = j;
                j++;
            }
        }

        if (left[n] != m) return true;

        right[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            if (left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
