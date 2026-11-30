class Cashier {
    int count , n , discount ;
    HashMap<Integer , Integer > mp ;  

    public Cashier(int n, int discount, int[] pro, int[] pri) {
        this.n = n ; 
        this.discount = discount;
        mp = new HashMap<>();
        count = 0 ;
        for(int i = 0 ; i < pro.length  ; i++)
        mp.put(pro[i] , pri[i]) ; 

    }
    
    public double getBill(int[] pro, int[] amount) {
        double ans = 0 ; 
        count++; 
        for(int i = 0 ; i < pro.length; i++){
            ans += mp.get(pro[i]) * amount[i] ;
        }   
        if(count % n == 0 ) {
            ans  =  ans * (100-discount) / 100 ; 
        }
    return ans ; 
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */