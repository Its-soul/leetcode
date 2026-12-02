
import java.util.*;

class DSU {
    public int[] parent;
    public int[] size;

    public DSU(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
    }
}

class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        DSU dsu = new DSU(n);

        for (int i = 0; i < pairs.size(); i++) {
            int u = pairs.get(i).get(0);
            int v = pairs.get(i).get(1);

            dsu.union(u, v);
        }

        ArrayList<Character>[] groups = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);

            if (groups[root] == null) {
                groups[root] = new ArrayList<>();
            }

            groups[root].add(s.charAt(i));
        }

        for (int i = 0; i < n; i++) {
            if (groups[i] != null) {
                Collections.sort(groups[i]);
                Collections.reverse(groups[i]);
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);

            char ch = groups[root].remove(groups[root].size() - 1);

            result.append(ch);
        }

        return result.toString();
    }
}
