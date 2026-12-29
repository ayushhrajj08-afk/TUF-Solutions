class Solution {
    public boolean isPerfectSquare(int num){
        boolean issquare=false;
        for(long i=1;i*i<=num;i++){
            if(i*i==num){
                issquare=true;
            }
        }
        return issquare;
    }
}