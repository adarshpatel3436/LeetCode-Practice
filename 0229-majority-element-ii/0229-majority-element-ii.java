class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();

        int n = nums.length;

        int thresHold = n/3;

        Map<Integer, Integer> map = new HashMap<>();

        for(int val : nums){
            int freq = map.getOrDefault(val, 0) + 1;
            map.put(val, freq);

            if(freq == thresHold + 1){
                ans.add(val);
            }
        }

        return ans;
    }
}