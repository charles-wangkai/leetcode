import java.util.BitSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Solution {
  public int flipLights(int n, int m) {
    BitSet initialState = new BitSet();
    initialState.set(1, n);

    Set<BitSet> dp = Set.of(initialState);

    for (int i = 0; i < m; i++) {
      dp =
          dp.stream()
              .flatMap(state ->
                  Stream.of(
                      flip(n, state, 1, 1),
                      flip(n, state, 2, 2),
                      flip(n, state, 1, 2),
                      flip(n, state, 1, 3)))
              .collect(Collectors.toSet());
    }

    return dp.size();
  }

  BitSet flip(int n, BitSet state, int begin, int step) {
    BitSet result = (BitSet) state.clone();
    for (int i = begin; i <= n; i += step) {
      result.flip(i);
    }

    return result;
  }
}
