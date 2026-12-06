class Solution {

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int i = 0; i < pairs.length; i++) {

            int u = pairs[i][0];
            int v = pairs[i][1];

            if (!graph.containsKey(u)) {
                graph.put(u, new Stack<>());
            }

            graph.get(u).push(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {

            int out = outdegree.get(node);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();

        dfs(start, graph, path);

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node, Map<Integer, Stack<Integer>> graph, List<Integer> path) {

        while (graph.containsKey(node) && !graph.get(node).isEmpty()) {
            int next = graph.get(node).pop();
            dfs(next, graph, path);
        }

        path.add(node);
    }
}