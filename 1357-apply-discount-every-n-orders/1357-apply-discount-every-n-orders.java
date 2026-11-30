class Cashier {
    private final int n;
    private final double discountMultiplier;
    private int customerCount;
    private final Map<Integer, Integer> priceMap;
    public Cashier(int n, int discount, int[] product, int[] price) {
        this.n = n;
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.customerCount = 0;
        this.priceMap = new HashMap<>(product.length);
        for(int i=0; i<product.length; i++){
            priceMap.put(product[i], price[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double subTotal = 0;
        for(int i=0; i<product.length; i++){
            subTotal += priceMap.get(product[i])*amount[i];
        }
        if(customerCount % n == 0){
            return subTotal * discountMultiplier;
        }
        return subTotal;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */