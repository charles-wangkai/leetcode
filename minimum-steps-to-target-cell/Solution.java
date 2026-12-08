import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

class Solution {
  static final int[] R_OFFSETS = {-1, 0, 1, 0};
  static final int[] C_OFFSETS = {0, 1, 0, -1};

  public int minStepsToTarget(int[][] grid, int[] target) {
    int m = grid.length;
    int n = grid[0].length;

    int[][] distances = new int[m][n];
    for (int r = 0; r < m; ++r) {
      Arrays.fill(distances[r], -1);
    }
    distances[target[0]][target[1]] = 0;

    Queue<Point> queue = new ArrayDeque<>();
    queue.offer(new Point(target[0], target[1]));

    while (!queue.isEmpty()) {
      Point head = queue.poll();
      for (int direction = 0; direction < R_OFFSETS.length; ++direction) {
        if (((grid[head.r()][head.c()] >> direction) & 1) == 1) {
          int adjR = head.r() + R_OFFSETS[direction];
          int adjC = head.c() + C_OFFSETS[direction];
          if (!(adjR >= 0 && adjR < m && adjC >= 0 && adjC < n)) {
            return distances[head.r()][head.c()] + 1;
          }

          if (distances[adjR][adjC] == -1) {
            distances[adjR][adjC] = distances[head.r()][head.c()] + 1;
            queue.offer(new Point(adjR, adjC));
          }
        }
      }
    }

    return -1;
  }
}

record Point(int r, int c) {}
