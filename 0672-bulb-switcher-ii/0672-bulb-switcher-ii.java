class Solution {
    public int flipLights(int n, int p) {
        n = Math.min(3,n);

        if(p == 0) return 1 ;
        if(p==1) return n==1 ? 2 : n==2? 3 : 4 ;
        if(p==2) return n==1 ? 2: n==2 ? 4: 7 ;
        return n==1 ? 2 : n==2 ? 4 : 8; 
    }
}