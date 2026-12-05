class Solution {
    public boolean checkIfPangram(String sentence) {
        String alphab = "abcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < 26; i++) {
            int count = 0;
            char x = alphab.charAt(i);
            for (int j = 0; j < sentence.length(); j++) {
                if (x == sentence.charAt(j)) {
                    count++;
                }
            }
            if (count < 1) {
                return false;
            }
        }
        return true;
    }
}
