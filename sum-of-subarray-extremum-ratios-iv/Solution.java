// https://leetcode.com/problems/sum-of-subarray-extremum-ratios-iv/solutions/8654491/intuition-explained-in-detail-segment-tr-n9m9/

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
  public long extremumRatioSum(int[] nums) {
    int n = nums.length;

    int[] prevIndices = new int[n];
    int[] nextIndices = new int[n];
    Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < nums.length; ++i) {
      while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
        nextIndices[stack.pop()] = i;
      }

      prevIndices[i] = stack.isEmpty() ? -1 : stack.peek();

      stack.push(i);
    }
    for (int index : stack) {
      nextIndices[index] = n;
    }

    int maxValue = Arrays.stream(nums).max().getAsInt();

    SegTree segTree = new SegTree(nums);

    long result = 0;
    for (int i = 0; i < nums.length; ++i) {
      int m = nums[i];
      long total = (long) (i - prevIndices[i]) * (nextIndices[i] - i);
      result += total;

      for (int t = 2 * m; t <= maxValue; t += m) {
        int left = Math.max(prevIndices[i], segTree.findLeft(i, t));
        int right = Math.min(nextIndices[i], segTree.findRight(i, t));
        long below = (long) (i - left) * (right - i);
        if (below == total) {
          break;
        }

        result += total - below;
      }
    }

    return result;
  }
}

class SegTree {
  Node root;
  int n;

  SegTree(int[] values) {
    root = buildNode(values, 0, values.length - 1);
    n = values.length;
  }

  private Node buildNode(int[] values, int beginIndex, int endIndex) {
    Node node = new Node(beginIndex, endIndex);

    if (beginIndex == endIndex) {
      node.maxValue = values[beginIndex];
    } else {
      int middleIndex = (beginIndex + endIndex) / 2;
      node.left = buildNode(values, beginIndex, middleIndex);
      node.right = buildNode(values, middleIndex + 1, endIndex);

      node.pull();
    }

    return node;
  }

  int findLeft(int index, int valueLimit) {
    return nearest(index, valueLimit, true, root);
  }

  int findRight(int index, int valueLimit) {
    return nearest(index, valueLimit, false, root);
  }

  private int nearest(int index, int valueLimit, boolean leftOrRight, Node node) {
    int missing = leftOrRight ? -1 : n;

    if (node.maxValue < valueLimit
        || (leftOrRight && node.beginIndex >= index)
        || (!leftOrRight && node.endIndex <= index)) {
      return missing;
    }

    if (node.beginIndex == node.endIndex) {
      return node.beginIndex;
    }

    if (leftOrRight) {
      int subResult = nearest(index, valueLimit, leftOrRight, node.right);
      if (subResult != missing) {
        return subResult;
      }

      return nearest(index, valueLimit, leftOrRight, node.left);
    }

    int subResult = nearest(index, valueLimit, leftOrRight, node.left);
    if (subResult != missing) {
      return subResult;
    }

    return nearest(index, valueLimit, leftOrRight, node.right);
  }

  static class Node {
    int beginIndex;
    int endIndex;
    int maxValue;
    Node left;
    Node right;

    Node(int beginIndex, int endIndex) {
      this.beginIndex = beginIndex;
      this.endIndex = endIndex;
    }

    void pull() {
      maxValue = Math.max(left.maxValue, right.maxValue);
    }
  }
}
