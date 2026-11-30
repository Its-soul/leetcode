class Cashier {
    int cnt = 0;
    int n;
    int discount;
    Map<Integer, Integer> price = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; ++i)
            price.put(products[i], prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0.0d;

        for (int i = 0; i < product.length; ++i)
            total += price.get(product[i]) * amount[i];

        cnt++;

        if (cnt % n == 0)
            total *= (1 - discount / 100.0);

        return total;
    }
}