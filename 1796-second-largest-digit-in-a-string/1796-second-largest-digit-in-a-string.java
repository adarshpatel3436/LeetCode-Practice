class Solution {
    public int secondHighest(String s) {
        
        int largest = -1;
        int secondLarg = -1;

        for(char c : s.toCharArray()){

            if(c >= '0' && c <= '9'){
                int num = c - '0';
                if(num > largest){
                    secondLarg = largest;
                    largest = num;
                }else if (num < largest && num > secondLarg){
                    secondLarg = num;
                }
            }
        }

        return secondLarg;
    }
}