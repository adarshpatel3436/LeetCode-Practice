class Solution {
    public long maxProduct(int[] nums) {
        
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++){
            int abs = Math.abs(nums[i]);
            if(abs > max){
                secondMax = max;
                max = abs;
            }else if (abs > secondMax){
                secondMax = abs;
            }
        }

        return 1L * max * secondMax * 100000L;
    }
}