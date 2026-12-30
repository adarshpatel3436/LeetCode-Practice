class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];

        int score = 0;

        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            freq[ch - 'a']++;
        }

        for(int i = 0; i < chars.length(); i++){
            int count = freq[chars.charAt(i) - 'a'];

            if(count <= limits[i]){
                score += count;
            }else {
                score += limits[i];
            }
        }

        return score;
    }
}