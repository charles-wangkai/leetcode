import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Cashier {
  int n;
  int discount;
  Map<Integer, Integer> productIdToPrice;
  int count = 0;

  public Cashier(int n, int discount, int[] products, int[] prices) {
    this.n = n;
    this.discount = discount;
    productIdToPrice =
        IntStream.range(0, products.length)
            .boxed()
            .collect(Collectors.toMap(i -> products[i], i -> prices[i]));
  }

  public double getBill(int[] product, int[] amount) {
    ++count;

    return IntStream.range(0, product.length)
            .map(i -> productIdToPrice.get(product[i]) * amount[i])
            .sum()
        / 100.0
        * (100 - ((count % n == 0) ? discount : 0));
  }
}

// Your Cashier object will be instantiated and called as such:
// Cashier obj = new Cashier(n, discount, products, prices);
// double param_1 = obj.getBill(product,amount);
