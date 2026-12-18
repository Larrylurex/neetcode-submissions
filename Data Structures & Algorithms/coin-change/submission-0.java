class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] best = new int[amount + 1];
        Arrays.fill(best, amount + 1);
        best[0] = 0;

        for(int i = 1; i <= amount; i++) {
            for(int coin: coins) {
                if(coin <= i) {
                    best[i] = Math.min(best[i], best[i - coin] + 1);
                }
            }
        }
        return best[amount] > amount ? -1 : best[amount];
        
    }
}
