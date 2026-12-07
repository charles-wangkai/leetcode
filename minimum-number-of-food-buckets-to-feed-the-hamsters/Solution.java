class Solution {
  public int minimumBuckets(String hamsters) {
    int result = 0;
    char[] cells = hamsters.toCharArray();
    for (int i = 0; i < cells.length; ++i) {
      if (cells[i] == 'H' && !(i != 0 && cells[i - 1] == 'B')) {
        if (i != cells.length - 1 && cells[i + 1] == '.') {
          cells[i + 1] = 'B';
          ++result;
        } else if (i != 0 && cells[i - 1] == '.') {
          cells[i - 1] = 'B';
          ++result;
        } else {
          return -1;
        }
      }
    }

    return result;
  }
}