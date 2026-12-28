// https://leetcode.com/problems/number-of-subarrays-with-bitwise-and-equal-to-gcd-ii/solutions/8663135/offline-sweep-dual-bit-on-and-gcd-runs-o-wc21/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
  public long[] countSubarrays(int[] nums, int[][] queries) {
    Map<Integer, List<Integer>> rightToQueryIndices = new HashMap<>();
    for (int i = 0; i < queries.length; ++i) {
      rightToQueryIndices.putIfAbsent(queries[i][1], new ArrayList<>());
      rightToQueryIndices.get(queries[i][1]).add(i);
    }

    long[] result = new long[queries.length];
    LazySegTree lazySegTree = new LazySegTree(nums.length);
    List<Element> curr = List.of();
    for (int right = 0; right < nums.length; ++right) {
      int x = nums[right];

      List<Element> next = new ArrayList<>();
      next.add(new Element(x, x, right, right));

      for (Element element : curr) {
        int and = element.and & x;
        int gcd = gcd(element.gcd, x);
        if (next.getLast().and == and && next.getLast().gcd == gcd) {
          next.getLast().beginIndex = element.beginIndex;
        } else {
          next.add(new Element(and, gcd, element.beginIndex, element.endIndex));
        }
      }

      for (Element element : next) {
        if (element.and == element.gcd) {
          lazySegTree.update(element.beginIndex, element.endIndex, 1);
        }
      }

      for (int queryIndex : rightToQueryIndices.getOrDefault(right, List.of())) {
        result[queryIndex] = lazySegTree.query(queries[queryIndex][0], right);
      }

      curr = next;
    }

    return result;
  }

  int gcd(int x, int y) {
    return (y == 0) ? x : gcd(y, x % y);
  }
}

class Element {
  int and;
  int gcd;
  int beginIndex;
  int endIndex;

  Element(int and, int gcd, int beginIndex, int endIndex) {
    this.and = and;
    this.gcd = gcd;
    this.beginIndex = beginIndex;
    this.endIndex = endIndex;
  }
}

class LazySegTree {
  Node root;

  LazySegTree(int size) {
    root = buildNode(0, size - 1);
  }

  private Node buildNode(int beginIndex, int endIndex) {
    Node node = new Node(beginIndex, endIndex, 0);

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

  void update(int beginIndex, int endIndex, int delta) {
    update(beginIndex, endIndex, delta, root);
  }

  private void update(int beginIndex, int endIndex, int delta, Node node) {
    if (!(node.beginIndex > endIndex || node.endIndex < beginIndex)) {
      if (node.beginIndex >= beginIndex && node.endIndex <= endIndex) {
        node.apply(delta);
      } else {
        node.pushDown();

        update(beginIndex, endIndex, delta, node.left);
        update(beginIndex, endIndex, delta, node.right);

        node.pull();
      }
    }
  }

  long query(int beginIndex, int endIndex) {
    return query(beginIndex, endIndex, root);
  }

  private long query(int beginIndex, int endIndex, Node node) {
    if (node.beginIndex > endIndex || node.endIndex < beginIndex) {
      return 0;
    }
    if (node.beginIndex >= beginIndex && node.endIndex <= endIndex) {
      return node.getComputedSum();
    }

    node.pushDown();

    node.pull();

    return query(beginIndex, endIndex, node.left) + query(beginIndex, endIndex, node.right);
  }

  static class Node {
    int beginIndex;
    int endIndex;
    int delta;
    long sum;
    Node left;
    Node right;

    Node(int beginIndex, int endIndex, int delta) {
      this.beginIndex = beginIndex;
      this.endIndex = endIndex;
      this.delta = delta;
    }

    long getComputedSum() {
      return sum + delta * (endIndex - beginIndex + 1L);
    }

    void pushDown() {
      left.apply(delta);
      right.apply(delta);

      delta = 0;
    }

    void apply(int d) {
      delta += d;
    }

    void pull() {
      sum = left.getComputedSum() + right.getComputedSum();
    }
  }
}
