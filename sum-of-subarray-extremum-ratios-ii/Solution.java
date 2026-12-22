// https://leetcode.com/problems/sum-of-subarray-extremum-ratios-ii/solutions/8654024/intuition-explained-in-detail-brute-forc-zjuf/

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
  public double extremumRatioSum(int[] nums) {
    double result = 0;
    LazySegTree lazySegTree = new LazySegTree(nums.length);
    Deque<Integer> low = new ArrayDeque<>();
    Deque<Integer> high = new ArrayDeque<>();
    for (int i = 0; i < nums.length; ++i) {
      while (!low.isEmpty() && nums[low.peek()] > nums[i]) {
        int j = low.pop();
        int left = (low.isEmpty() ? -1 : low.peek()) + 1;
        lazySegTree.update(left, j, (double) nums[j] / nums[i]);
      }
      low.push(i);

      while (!high.isEmpty() && nums[high.peek()] < nums[i]) {
        int j = high.pop();
        int left = (high.isEmpty() ? -1 : high.peek()) + 1;
        lazySegTree.update(left, j, (double) nums[i] / nums[j]);
      }
      high.push(i);

      lazySegTree.update(i, i, null);

      result += lazySegTree.root.getComputedSum();
    }

    return result;
  }
}

class LazySegTree {
  Node root;

  LazySegTree(int n) {
    root = buildNode(0, n - 1);
  }

  private Node buildNode(int beginIndex, int endIndex) {
    Node node = new Node(beginIndex, endIndex, 1);

    if (beginIndex == endIndex) {
      node.sum = 0;
    } else {
      int middleIndex = (beginIndex + endIndex) / 2;
      node.left = buildNode(beginIndex, middleIndex);
      node.right = buildNode(middleIndex + 1, endIndex);

      node.pull();
    }

    return node;
  }

  void update(int beginIndex, int endIndex, Double factor) {
    update(beginIndex, endIndex, factor, root);
  }

  private void update(int beginIndex, int endIndex, Double factor, Node node) {
    if (!(node.beginIndex > endIndex || node.endIndex < beginIndex)) {
      if (node.beginIndex >= beginIndex && node.endIndex <= endIndex) {
        if (factor == null) {
          node.sum = 1;
        } else {
          node.apply(factor);
        }
      } else {
        node.pushDown();

        update(beginIndex, endIndex, factor, node.left);
        update(beginIndex, endIndex, factor, node.right);

        node.pull();
      }
    }
  }

  static class Node {
    int beginIndex;
    int endIndex;
    double factor;
    double sum;
    Node left;
    Node right;

    Node(int beginIndex, int endIndex, double factor) {
      this.beginIndex = beginIndex;
      this.endIndex = endIndex;
      this.factor = factor;
    }

    double getComputedSum() {
      return sum * factor;
    }

    void pushDown() {
      left.apply(factor);
      right.apply(factor);

      factor = 1;
    }

    void apply(double f) {
      factor *= f;
    }

    void pull() {
      sum = left.getComputedSum() + right.getComputedSum();
    }
  }
}
