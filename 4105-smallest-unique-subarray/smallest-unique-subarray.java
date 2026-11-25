class Solution {
    int n , maxval;
    int M = 1000000000 + 7 ; 
    public int smallestUniqueSubarray(int[] nums) {
        n = nums.length ;  maxval = Integer.MIN_VALUE ; 
        int start = 1 , last = n , ans = n ;
        for(int val : nums) maxval = Math.max(maxval,val);
        while(start <= last){
            int mid = start + (last - start)/2 ;
            if(ok(mid,nums,maxval+1)){
                ans = mid;
                last = mid - 1 ; 
            } else {
                start = mid + 1 ;
            }
        }
    return ans ;
    }
    long pow(long base, int exp) {
        long ans = 1;
        base %= M;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                ans = (ans * base) % M;
            }
            base = (base * base) % M;
            exp >>= 1;
        }
    return ans;
}
    boolean ok(int mid, int[] nums , int base){
        int i = 0 , j = 0 ;
        HashMap<Long,Integer> mp = new HashMap<>();
        Long hash = 0L ;
        long power = pow(base, mid);
        while(j < n){
            hash = (((hash * (long)base))%M + (long)nums[j] ) % M;
            if(j-i+1 > mid){
                // hash -=  (long)Math.pow(base, mid-1) * nums[i];
                hash = (hash - power * nums[i] % M + M) % M;
                i++;
            }
            if (j - i + 1 == mid) {
                mp.put(hash, mp.getOrDefault(hash, 0) + 1);
            }
        j++;
        }
        for(int val : mp.values()) if(val == 1) return true;
    return false ;
    }
}