import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
  static final int BASE = 10;

  public int sortArray(int[] nums, int[] pre, int[] cost) {
    int n = nums.length;

    int targetCode = encode(Arrays.stream(nums).sorted().toArray());

    Map<Integer, Integer> codeToDistance = new HashMap<>();

    PriorityQueue<Element> pq = new PriorityQueue<>(Comparator.comparing(Element::distance));
    pq.offer(new Element(encode(nums), 0));

    while (!pq.isEmpty()) {
      Element head = pq.poll();
      if (head.code() == targetCode) {
        return head.distance();
      }

      if (!codeToDistance.containsKey(head.code())) {
        codeToDistance.put(head.code(), head.distance());

        int[] values = decode(n, head.code());
        for (int i = 0; i < pre.length; ++i) {
          int code = encode(reverse(values, pre[i]));
          if (!codeToDistance.containsKey(code)) {
            pq.offer(new Element(code, head.distance() + cost[i]));
          }
        }
      }
    }

    return -1;
  }

  int[] reverse(int[] values, int prefixLength) {
    int[] result = values.clone();
    for (int i = 0, j = prefixLength - 1; i < j; ++i, --j) {
      int temp = result[i];
      result[i] = result[j];
      result[j] = temp;
    }

    return result;
  }

  int encode(int[] values) {
    int result = 0;
    for (int value : values) {
      result = result * BASE + value;
    }

    return result;
  }

  int[] decode(int size, int code) {
    int[] result = new int[size];
    for (int i = result.length - 1; i >= 0; --i) {
      result[i] = code % BASE;
      code /= BASE;
    }

    return result;
  }
}

record Element(int code, int distance) {}
