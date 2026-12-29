class Solution {
  public int maxProfit(int n, int[][] edges, int[] score) {
    int[] requirements = new int[n];
    for (int[] edge : edges) {
      requirements[edge[1]] |= 1 << edge[0];
    }

    int[] maxProfits = new int[1 << n];
    for (int mask = 0; mask < 1 << n; ++mask) {
      if (mask == 0 || maxProfits[mask] != 0) {
        for (int node = 0; node < n; ++node) {
          if (((mask >> node) & 1) == 0 && (mask & requirements[node]) == requirements[node]) {
            int nextMask = mask + (1 << node);
            maxProfits[nextMask] =
                Math.max(
                    maxProfits[nextMask],
                    maxProfits[mask] + (Integer.bitCount(mask) + 1) * score[node]);
          }
        }
      }
    }

    return maxProfits[maxProfits.length - 1];
  }
}