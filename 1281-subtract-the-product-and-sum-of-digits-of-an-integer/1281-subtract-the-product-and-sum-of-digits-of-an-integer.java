class Solution {
    public int subtractProductAndSum(int n) {
        int s=0;
        int p=1;
        int copy=n;
        while(n!=0){
            int x=n%10;
            s+=x;
            n/=10;
        }
        while(copy!=0){
            int x=copy%10;
            p*=x;
            copy/=10;
        }
        int a=p-s;
        return a;
    }
}