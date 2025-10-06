/**
 * Best Time to Buy & Sell Stock (single transaction).
 * Greedy single pass.
 * T: O(n), S: O(1)
 */
class BestTimeToBuySellStock {
    static int maxProfit(int[] prices){
        int minSoFar = Integer.MAX_VALUE, best=0;
        for(int p: prices){
            if (p < minSoFar) minSoFar = p;
            else best = Math.max(best, p - minSoFar);
        }
        return best;
    }
    public static void main(String[] args){
        int[] prices={7,1,5,3,6,4};
        System.out.println(maxProfit(prices)); // 5
    }
}
