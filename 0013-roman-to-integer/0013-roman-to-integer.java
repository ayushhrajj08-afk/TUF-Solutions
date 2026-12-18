class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> rome= new HashMap<>(Map.ofEntries(
            Map.entry('I',1),
            Map.entry('V',5),
            Map.entry('X',10),
            Map.entry('L',50),
            Map.entry('C',100),
            Map.entry('D',500),
            Map.entry('M',1000)
        ));
        int ans=0;
        for(int i=0;i<s.length()-1;i++){
            if(rome.get(s.charAt(i+1))>rome.get(s.charAt(i))){
                ans-=rome.get(s.charAt(i));
            }
            else{
            ans+=rome.get(s.charAt(i));
            }
        }
        ans+=rome.get(s.charAt(s.length()-1));
        return ans;
    }
}