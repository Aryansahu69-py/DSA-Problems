class Solution {
    public boolean canAliceWin(int n) {
        int canpick = 10 ;
        int k =0;
        while(n>=canpick){
            n -=canpick;
            canpick--;
            k++;
        };
        return k%2 ==1;
    }
}