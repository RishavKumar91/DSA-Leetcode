class Solution {
    long gcd(long a , long b){
        while(a%b != 0){
            long rm = a%b ;
            a = b ; 
            b = rm ; 
        }
    return b ; 
    }
    // long kitnaaaya(long n, int a, int b, int c){
    //     long ans  = n/a + n/b + n/c ;
    //     long abhcf = gcd(a,b) ; 
    //     long bchcf = gcd(b,c) ; 
    //     long achcf = gcd(a,c) ;
    //     long abchcf = gcd(abhcf,c) ; 
    //     ans -= n / ((a*b) / abhcf) ; ans -=  n /  ((c*b) / bchcf) ;  
    //     ans -= n /  ((a*c) / achcf) ; 
    //     ans += n /  (a*b*c )/ abchcf ; 
    // return ans ;
    // }
    long kitnaaaya(long n, int a, int b, int c) {
    long ab = (long)a / gcd(a,b) * b;
    long bc = (long)b / gcd(b,c) * c;
    long ac = (long)a / gcd(a,c) * c;

    long abc = ab / gcd(ab,c) * c;

    return n/a + n/b + n/c
         - n/ab - n/bc - n/ac
         + n/abc;
}
    public int nthUglyNumber(int n, int a, int b, int c) {
        long start = 1 ,  last =  2000000000 ; 
        while(start < last){
            long mid = start + (last-start) / 2 ;
            long ans = kitnaaaya(mid,a,b,c) ; 
            if (kitnaaaya(mid, a, b, c) >= n)
                last = mid;
            else
                start = mid + 1;
        }
    return (int)start ;
    }
}