import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // prereqMask[v] stores a bitmask of all nodes u such that there is a directed edge u -> v
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            // 1-based position of the next node to place
            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                // Skip if v is already processed
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check if all prerequisites of v have already been processed
                if ((mask & prereqMask[v]) == prereqMask[v]) {
                    int nextMask = mask | (1 << v);
                    int candidate = dp[mask] + score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
