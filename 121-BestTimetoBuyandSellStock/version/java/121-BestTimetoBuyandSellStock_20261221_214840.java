// Last updated: 12/21/2026, 9:48:40 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3
4        int minprofit=prices[0];
5        int maxprofit=0;
6
7        for(int i=0;i<prices.length;i++){
8            if(prices[i]<minprofit){
9                minprofit=prices[i];
10            }
11            int profit=prices[i]-minprofit;
12
13            if(profit>maxprofit){
14                maxprofit=profit;
15            }
16        }
17        return maxprofit;
18    }
19}