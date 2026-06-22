package com.ctrip.tour.tripservice.greed;

/**
 * @Author Andy Cao
 * @Date 2026/6/22 16:25
 * @Version 1.0
 * @Desc 买卖股票的最佳时机
 */
public class L121 {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int ans=0;
        for (int i = 0; i < prices.length; i++){
            minPrice=Math.min(minPrice, prices[i]);
            ans=Math.max(ans, prices[i]-minPrice);
        }
        return ans;
    }
}
