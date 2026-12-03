class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign unique groups to ungrouped items
        int G = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = G++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        for (int i = 0; i < G; i++) groupGraph.add(new ArrayList<>());

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[G];

        for (int v = 0; v < n; v++) {
            for (int u : beforeItems.get(v)) {
                itemGraph.get(u).add(v);
                itemIndeg[v]++;
                if (group[u] != group[v]) {
                    groupGraph.get(group[u]).add(group[v]);
                    groupIndeg[group[v]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndeg, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndeg, G);

        if (itemOrder.size() != n || groupOrder.size() != G) {
            return new int[0];
        }

        // Bucket items by group, preserving item topological order
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < G; i++) buckets.add(new ArrayList<>());
        for (int item : itemOrder) {
            buckets.get(group[item]).add(item);
        }

        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : buckets.get(g)) {
                res[idx++] = item;
            }
        }
        return res;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indeg, int size) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (indeg[i] == 0) queue.add(i);
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int x = queue.poll();
            order.add(x);
            for (int y : graph.get(x)) {
                if (--indeg[y] == 0) queue.add(y);
            }
        }
        return order;
    }
}