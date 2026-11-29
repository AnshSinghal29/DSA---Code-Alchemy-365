
class Solution {

    int[] parent;

    // Find the ultimate parent
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Merge two groups
    public void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px != py) {
            parent[px] = py;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions,
                                    int[][] requests) {

        parent = new int[n];

        // Initially everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int x = find(r[0]);
                int y = find(r[1]);

                // Check whether merging violates a restriction
                if ((pu == x && pv == y) ||
                    (pu == y && pv == x)) {

                    valid = false;
                    break;
                }
            }

            ans[i] = valid;

            // Merge only if request is valid
            if (valid) {
                union(pu, pv);
            }
        }

        return ans;
    }
}
