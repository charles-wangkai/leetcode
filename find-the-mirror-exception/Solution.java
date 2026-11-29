import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

class Solution {
  public int findMirrorException(int[] nums) {
    Set<Integer> set = Arrays.stream(nums).boxed().collect(Collectors.toSet());

    return set.stream()
        .filter(x ->
            !set.contains(
                Integer.parseInt(new StringBuilder(String.valueOf(x)).reverse().toString())))
        .findAny()
        .orElse(-1);
  }
}