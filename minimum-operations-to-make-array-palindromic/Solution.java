import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
  public int minOperations(int[] nums) {
    Map<Integer, Integer> valueToCompressed = new HashMap<>();
    for (int value : nums) {
      valueToCompressed.putIfAbsent(value, valueToCompressed.size());
    }

    int[] compressed = Arrays.stream(nums).map(valueToCompressed::get).toArray();

    Dsu dsu = new Dsu(valueToCompressed.size());

    int result = 0;
    for (int i = 0, j = compressed.length - 1; i < j; ++i, --j) {
      int leader1 = dsu.find(compressed[i]);
      int leader2 = dsu.find(compressed[j]);
      if (leader1 != leader2) {
        dsu.union(leader1, leader2);
        ++result;
      }
    }

    return result;
  }
}

class Dsu {
  int[] parentOrSizes;

  Dsu(int n) {
    parentOrSizes = new int[n];
    Arrays.fill(parentOrSizes, -1);
  }

  int find(int a) {
    if (parentOrSizes[a] < 0) {
      return a;
    }

    parentOrSizes[a] = find(parentOrSizes[a]);

    return parentOrSizes[a];
  }

  void union(int a, int b) {
    int aLeader = find(a);
    int bLeader = find(b);
    if (aLeader != bLeader) {
      parentOrSizes[aLeader] += parentOrSizes[bLeader];
      parentOrSizes[bLeader] = aLeader;
    }
  }

  int getSize(int a) {
    return -parentOrSizes[find(a)];
  }

  Map<Integer, List<Integer>> buildLeaderToGroup() {
    Map<Integer, List<Integer>> leaderToGroup = new HashMap<>();
    for (int i = 0; i < parentOrSizes.length; ++i) {
      int leader = find(i);
      leaderToGroup.putIfAbsent(leader, new ArrayList<>());
      leaderToGroup.get(leader).add(i);
    }

    return leaderToGroup;
  }
}
