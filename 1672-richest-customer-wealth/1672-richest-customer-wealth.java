class Solution {
    public int maximumWealth(int[][] accounts) {
        HashMap<Integer,Integer> MOP =new HashMap<>();
        for(int i=0;i<accounts.length;i++){
            int richest=0;
            for(int j=0;j<accounts[0].length;j++){
                richest+=accounts[i][j];
            }
            MOP.put(i,richest);
        }
        int q=MOP.get(0);
        for(int p=1;p<accounts.length;p++){
            if(MOP.get(p)>q){
                q=MOP.get(p);
            }
        }
        return q;
    }
}