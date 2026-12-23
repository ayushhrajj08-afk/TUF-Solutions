class Solution {
    public String reversePrefix(String s, int k) {
        // 0123 (lenth=4) if k=2
        //"abcd"
        int i=0;
        int j=k-1;
        char[] chars=s.toCharArray();
        while(j>i){
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
            i++;
            j--;
        }
        String p=new String(chars);
        return p;
    }
}