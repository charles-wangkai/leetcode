import java.util.ArrayList;
import java.util.List;

class Solution {
  public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
    SegTree segTree = new SegTree(nums);

    List<Long> result = new ArrayList<>();
    for (int[] query : queries) {
      if (query[0] == 1) {
        int idx = query[1];
        int val = query[2];

        segTree.update(idx, val);
      } else {
        int l = query[1];
        int r = query[2];

        result.add(segTree.query(l, r));
      }
    }

    return result;
  }
}

class SegTree {
  Node root;

  SegTree(int[] values) {
    root = buildNode(values, 0, values.length - 1);
  }

  private Node buildNode(int[] values, int beginIndex, int endIndex) {
    Node node = new Node(beginIndex, endIndex);

    if (beginIndex == endIndex) {
      node.weightedSum = values[beginIndex];
      node.sum = values[beginIndex];
    } else {
      int middleIndex = (beginIndex + endIndex) / 2;
      node.left = buildNode(values, beginIndex, middleIndex);
      node.right = buildNode(values, middleIndex + 1, endIndex);

      node.pull();
    }

    return node;
  }

  void update(int index, int value) {
    update(index, value, root);
  }

  private void update(int index, int value, Node node) {
    if (node.beginIndex <= index && node.endIndex >= index) {
      if (node.beginIndex == node.endIndex) {
        node.weightedSum = value;
        node.sum = value;
      } else {
        update(index, value, node.left);
        update(index, value, node.right);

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
      return node.weightedSum + node.sum * (node.beginIndex - beginIndex);
    }

    return query(beginIndex, endIndex, node.left) + query(beginIndex, endIndex, node.right);
  }

  static class Node {
    int beginIndex;
    int endIndex;
    long weightedSum;
    long sum;
    Node left;
    Node right;

    Node(int beginIndex, int endIndex) {
      this.beginIndex = beginIndex;
      this.endIndex = endIndex;
    }

    void pull() {
      weightedSum =
          left.weightedSum + (right.weightedSum + right.sum * (right.beginIndex - left.beginIndex));
      sum = left.sum + right.sum;
    }
  }
}
