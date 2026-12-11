class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;

        if(n < 2) {
            return 0;
        }

        int b = -prices[0];
        int s = 0;
        int c = 0;

        for(int i = 1; i < n; i++) {

            int pb = b;
            int ps = s;
            int pc = c;

            b = Math.max(pb, pc - prices[i]);

            s = pb + prices[i];

            c = Math.max(pc, ps);
        }

        return Math.max(s, c);
    }
}