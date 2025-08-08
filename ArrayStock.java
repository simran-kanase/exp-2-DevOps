public class ArrayStock {

    public static int buyAndSellStock(int prices[]) {
        int BuyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < BuyPrice) {
                BuyPrice = prices[i];  // Update BuyPrice if a lower price is found
            } else {
                int profit = prices[i] - BuyPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println(buyAndSellStock(prices)); 
    }
}
