# 🧩 Process Restricted Friend Requests Using DSU and BitSets

# Intuition
<!-- Describe your first thoughts on how to solve this problem. -->
We need to keep track of friendship groups and make sure merging two groups doesn't violate any restriction.

Instead of checking every person individually, we can use DSU to keep track of groups and BitSet to quickly check whether two groups have any restrictions between them.

# Approach
<!-- Describe your approach to solving the problem. -->
- Use DSU to manage friendship groups.

- friends[i] stores all members of group i.
- banned[i] stores all people restricted from group i.
- For each request, find the roots of both groups.
- Check if the friends of one group intersect with the restrictions of the other using intersects().
- If there is no conflict, merge the groups and update their friends and restrictions using or().


# ⏱️ Complexity

- **Time complexity:** O(Q × N / 64) for BitSet operations in the worst case, where Q is the number of requests and N is the number of people.
- **Space complexity:** O(N² / 64) for storing the friends and banned BitSets.

##### heading
# Code
```java []
class Solution {

    int[] parent;
    BitSet[] friends;
    BitSet[] banned;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu != pv) {
            parent[pv] = pu;
            friends[pu].or(friends[pv]);
            banned[pu].or(banned[pv]);
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        friends = new BitSet[n];
        banned = new BitSet[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;

            friends[i] = new BitSet(n);
            friends[i].set(i);

            banned[i] = new BitSet(n);
        }

        for (int i = 0; i < restrictions.length; i++) {
            int x = restrictions[i][0];
            int y = restrictions[i][1];

            banned[x].set(y);
            banned[y].set(x);
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            boolean canMerge = !friends[pu].intersects(banned[pv]);

            if (canMerge) {
                union(pu, pv);
            }

            result[i] = canMerge;
        }

        return result;
    }
}
```