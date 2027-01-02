class Solution {
    public int secondHighest(String s) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(Character.isDigit(ch)){
                int num = ch - '0';

                map.put(num, map.getOrDefault(num, 0) + 1);
            }
        }

        int largest = -1;
        int secondLargest = -1;

        for(int num : map.keySet()){

            if(num > largest){
                secondLargest = largest;
                largest = num;
            }
            else if(num > secondLargest){
                secondLargest = num;
            }
        }

        return secondLargest;
    }
}