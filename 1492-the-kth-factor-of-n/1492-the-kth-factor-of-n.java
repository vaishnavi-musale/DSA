class Solution {
    public int kthFactor(int n, int k) {
        for(int i = 1; i <= (int)Math.sqrt(n); i++){
            if(n % i == 0) k--;
            if(k == 0) return i;
        }
        for(int i = (int)Math.sqrt(n); i >= 1; i--){
            if(n % i == 0){
                if(i != n/i) k--;
            }
            if(k == 0) return n/i;
        }
        return -1;        
    }
}