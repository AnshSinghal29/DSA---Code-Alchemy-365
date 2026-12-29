
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int totalMasks = 1 << n;

        // need[i] stores prerequisites of node i
        int[] need = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        // dp[mask] = maximum profit for processed nodes
        int[] dp = new int[totalMasks];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Position of the next node (1-based)
            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & need[i]) == need[i]) {

                    int newMask = mask | (1 << i);

                    int newProfit = dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], newProfit);
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
