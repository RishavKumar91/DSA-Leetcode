class Solution {
    int n ; 
    int factors[] ; 
    int dp[][] ; 
    public int maximumSaleItems(int[][] items, int budget) {
        n = items.length ;
        factors = new int[n] ; dp = new int[n+1][budget+1];
        for(int tmp[] : dp) Arrays.fill(tmp,-1); 
        for(int i = 0 ; i < n ; i++){
            int count = 0 ;
            for(int j = 0 ; j < n ; j++){
                if(i == j ) continue ; 
                if(items[j][0] % items[i][0] == 0 ) count++;
            }
            factors[i] = count ;
        } 
    return hlpr(n , budget, items , 10000); 
    }
    int hlpr(int n , int budget , int[][] items, int minval){
        if(n == 0){
            return budget/minval ;
        }
        if(dp[n][budget] != -1) return dp[n][budget] ;
        minval = Math.min(minval , items[n-1][1] );
        int skip = hlpr(n-1,budget,items,minval);
        int take = 0 ; 
        if(items[n-1][1] <= budget ) 
            take = 1 + factors[n-1] + hlpr(n-1 , budget - items[n-1][1] , items , minval) ; 
    return dp[n][budget] =  Math.max(take , skip ) ;
    }
}