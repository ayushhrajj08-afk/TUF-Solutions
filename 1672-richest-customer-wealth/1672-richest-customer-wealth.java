class Solution {
    public int maximumWealth(int[][] accounts) {
        int mw=0;
        for(int i=0;i<accounts.length;i++){
            int richest=0;
            for(int j=0;j<accounts[0].length;j++){
                richest+=accounts[i][j];
            }
            if(richest>mw){
                mw=richest;
            }
        }
        return mw;
    }
}