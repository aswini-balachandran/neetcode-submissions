class Solution {
    public int maxProfit(int[] prices) {
        int mincp= prices[0];
        int maxprofit=0;
        int profit=0;
        for(int i=1;i<prices.length;i++ ){
           mincp=Math.min(mincp,prices[i]);
           if(mincp<prices[i]){
            profit= prices[i]-mincp;
           }
        
        maxprofit=Math.max(profit,maxprofit);
        }
        return maxprofit;
    }
}
