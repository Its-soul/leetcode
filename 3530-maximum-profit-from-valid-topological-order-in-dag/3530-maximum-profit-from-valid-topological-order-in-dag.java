class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        ArrayList<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();
        int[] indegree = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj[u].add(v);
            indegree[v]++;
        }
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return solve(0, n, indegree, adj, score, dp);
    }

    public int solve(int mask, int n, int[] indegree, ArrayList<Integer>[] adj, int[] score, int[] dp) {
        int pos = Integer.bitCount(mask) + 1;
        int ans = 0;

        if (mask == (1 << n) - 1)
            return 0;
        if (dp[mask] != -1)
            return dp[mask];
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0)
                continue;
            if (indegree[i] > 0)
                continue;          
            for (int child : adj[i])
                indegree[child]--;

            ans = Math.max(ans,score[i] * pos + solve(mask | (1 << i), n, indegree, adj, score, dp));
            // Backtrack indegree
            for (int child : adj[i])
                indegree[child]++;
        }
        return dp[mask] = ans;
    }
}
