class Solution {
    public int minDeletion(String s, int k) {
        int count = 0;

        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }


        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                count++;
            }
        }

        int ans = 0;

        while(count > k){
            int min = Integer.MAX_VALUE;
            int index = -1;

            for(int i = 0; i < 26; i++){
                if(freq[i] > 0 && freq[i] < min){
                    min = freq[i];
                    index = i;
                }
            }

            ans += freq[index];
            freq[index] = 0;
            count--;
        }
        return ans;
    }
}