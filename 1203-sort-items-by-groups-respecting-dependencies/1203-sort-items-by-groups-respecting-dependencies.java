import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: Assign unique group IDs to items with group[i] == -1
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // Step 2: Initialize adjacency lists and in-degree arrays for both items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Build both graphs based on beforeItems
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // Step 3: Topological sort on groups and items
        List<Integer> sortedGroups = topologicalSort(groupGraph, groupIndegree, groupId);
        List<Integer> sortedItems = topologicalSort(itemGraph, itemIndegree, n);

        // If a cycle exists in either graph, no valid ordering is possible
        if (sortedGroups.isEmpty() || sortedItems.isEmpty()) {
            return new int[0];
        }

        // Step 4: Group sorted items according to their group ID
        Map<Integer, List<Integer>> orderedGroups = new HashMap<>();
        for (int item : sortedItems) {
            orderedGroups.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Merge items following the topological order of groups
        int[] result = new int[n];
        int idx = 0;
        for (int grp : sortedGroups) {
            for (int item : orderedGroups.getOrDefault(grp, Collections.emptyList())) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree, int count) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == count ? order : new ArrayList<>();
    }
}