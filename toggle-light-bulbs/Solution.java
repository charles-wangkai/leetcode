import java.util.BitSet;
import java.util.List;

class Solution {
  public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
    BitSet state = new BitSet();
    for (int bulb : bulbs) {
      state.flip(bulb);
    }

    return state.stream().boxed().toList();
  }
}