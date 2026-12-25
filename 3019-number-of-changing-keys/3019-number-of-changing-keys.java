class Solution {
    public int countKeyChanges(String s) {
        int ans=0;
        int i=0;
        while(i<=s.length()-2){
            int p=(int)s.charAt(i)-(int)s.charAt(i+1);
            if(p==32 || p==0 ||p==-32){
                i++;
                continue;
            }
            else{
                ans++;
            }
            i++;
        }
        return ans;
    }
}