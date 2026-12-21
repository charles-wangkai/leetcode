import java.util.Arrays;

class Solution {
  public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
    int n = events.length;

    long[][] dp = new long[3][n];
    for (int state = 0; state < dp.length; ++state) {
      Arrays.fill(dp[state], Long.MIN_VALUE);
    }
    for (int state = 0; state < 3; ++state) {
      dp[state][0] = events[0][state];
    }

    for (int i = 1; i < events.length; ++i) {
      long[][] nextDp = new long[3][n];
      for (int state = 0; state < dp.length; ++state) {
        Arrays.fill(nextDp[state], Long.MIN_VALUE);
      }

      for (int prevState = 0; prevState < 3; ++prevState) {
        for (int prevSameCount = 0; prevSameCount < n; ++prevSameCount) {
          if (dp[prevState][prevSameCount] != Long.MIN_VALUE) {
            for (int state = 0; state < 3; ++state) {
              int sameCount = (state == prevState) ? (prevSameCount + 1) : 0;

              nextDp[state][sameCount] =
                  Math.max(
                      nextDp[state][sameCount],
                      dp[prevState][prevSameCount]
                          + events[i][state]
                          - ((state == prevState)
                              ? ((prevSameCount + 1L) * decay[state])
                              : transitionCost[prevState][state]));
            }
          }
        }
      }

      dp = nextDp;
    }

    long result = Long.MIN_VALUE;
    for (int i = 0; i < dp.length; ++i) {
      for (int j = 0; j < dp[i].length; ++j) {
        result = Math.max(result, dp[i][j]);
      }
    }

    return result;
  }
}