class Solution {
    public int majorityElement(int[] nums) {
        int threshold = nums.length / 2;

        Map<Integer, Integer> map = new HashMap<>();

        for(int val : nums){
            int freq = map.getOrDefault(val, 0) + 1;
            map.put(val, freq);

            if(freq > threshold){
                return val;
            }
        }

        return -1;
    }
}