class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount;
                groupCount++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        int[] itemInDegree = new int[n];
        int[] groupInDegree = new int[groupCount];

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemInDegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupInDegree[group[i]]++;
                }
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> groupOrder = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            if (groupInDegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int curr = queue.poll();
            groupOrder.add(curr);

            for (int next : groupGraph.get(curr)) {
                groupInDegree[next]--;

                if (groupInDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (groupOrder.size() != groupCount) {
            return new int[0];
        }

        queue.clear();

        List<Integer> itemOrder = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (itemInDegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int curr = queue.poll();
            itemOrder.add(curr);

            for (int next : itemGraph.get(curr)) {
                itemInDegree[next]--;

                if (itemInDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[index] = item;
                index++;
            }
        }

        return ans;
    }
}
