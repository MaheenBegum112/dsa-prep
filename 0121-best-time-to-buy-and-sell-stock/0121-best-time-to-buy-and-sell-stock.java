class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int sp=0;
        int cp=prices[0];
        int maxprofit=0;
        for(int i=1;i<n;i++){
            if(prices[i]<cp){
                cp=prices[i];
            }
            else{
                sp=prices[i];
            
            if((sp-cp)>maxprofit){
                maxprofit=sp-cp;
            } 
            }

        }
        return maxprofit;
        
    }
}