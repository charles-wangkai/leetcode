import java.util.HashSet;
import java.util.Set;

class Solution {
  public int longestMirrorSubsequence(int[] nums) {
    int n = nums.length;

    @SuppressWarnings("unchecked")
    Set<Integer>[][] leftDp = new Set[n][n];
    for (int i = 0; i < n; ++i) {
      leftDp[i][0] = Set.of(0);
      for (int j = 1; j < n; ++j) {
        leftDp[i][j] = new HashSet<>();

        if (i != 0) {
          leftDp[i][j].addAll(leftDp[i - 1][j]);

          for (int sum : leftDp[i - 1][j - 1]) {
            leftDp[i][j].add(sum + nums[i - 1]);
          }
        }
      }
    }

    @SuppressWarnings("unchecked")
    Set<Integer>[][] rightDp = new Set[n][n];
    for (int i = n - 1; i >= 0; --i) {
      rightDp[i][0] = Set.of(0);
      for (int j = 1; j < n; ++j) {
        rightDp[i][j] = new HashSet<>();

        if (i != n - 1) {
          rightDp[i][j].addAll(rightDp[i + 1][j]);

          for (int sum : rightDp[i + 1][j - 1]) {
            rightDp[i][j].add(sum + nums[i + 1]);
          }
        }
      }
    }

    int result = 0;
    for (int i = 0; i < n; ++i) {
      result = Math.max(result, 1 + computeMaxHalfLength(leftDp[i], rightDp[i]) * 2);
    }
    for (int i = 0; i + 1 < n; ++i) {
      result = Math.max(result, computeMaxHalfLength(leftDp[i + 1], rightDp[i]) * 2);
    }

    return result;
  }

  int computeMaxHalfLength(Set<Integer>[] leftSums, Set<Integer>[] rightSums) {
    for (int i = leftSums.length - 1; ; --i) {
      for (int leftSum : leftSums[i]) {
        if (rightSums[i].contains(leftSum)) {
          return i;
        }
      }
    }
  }
}
