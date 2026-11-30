class Cashier {


    private int n;
    private int discount;
    private int[] priceOf;
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.priceOf = new int[201];
        for (int i = 0; i < products.length; i++) {
            priceOf[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        long bill = 0;
        for (int j = 0; j < product.length; j++) {
            bill += (long) amount[j] * priceOf[product[j]];
        }
        if (count % n == 0) {
            return bill * (100 - discount) / 100.0;
        }
        return (double) bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */