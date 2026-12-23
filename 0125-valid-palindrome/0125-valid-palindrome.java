class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        String p="";
        for(int i=s.length()-1;i>=0;i--){
            if((int)s.charAt(i)<48 || ((int)s.charAt(i)>57 && (int)s.charAt(i)<97) || (int)s.charAt(i)>122){
                continue;
            }
            else{
                p+=s.charAt(i);
            }
        }
        String b="";
        for(int j=p.length()-1;j>=0;j--){
            b+=p.charAt(j);
        }
        if(b.equals(p)){
            return true;
        }
        return false;
    }
}