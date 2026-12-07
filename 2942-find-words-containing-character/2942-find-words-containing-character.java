class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        String b=""+x;
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            String p=words[i];
            if(p.contains(b)== true){
                l.add(i);
            }
            else{
                continue;
            }
        }
        return l;
    }
}