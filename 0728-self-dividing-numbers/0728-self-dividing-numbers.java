class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {

        ArrayList<Integer> list = new ArrayList<>();

        
        for(int i = left; i <= right; i++){
            String s = String.valueOf(i);
            int cnt = 0;
            
            for(int j = 0; j < s.length(); j++){
                char c = s.charAt(j);
                int dig = c - '0';
                if(dig == 0){
                    cnt = -1;
                    break;
                }
                if(i % dig == 0) {
                    cnt++;
                }
            }

            if(cnt == s.length()){
                int ans = Integer.parseInt(s);
                list.add(ans);
            }
            
        }
        return list;
    }
}