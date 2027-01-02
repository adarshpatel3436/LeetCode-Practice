class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        
        if(n < 3){
            return new ArrayList<>();
        }

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0; i <= n - 3; i++){
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }

            int n1 = nums[i];

            int target = -n1;

            twoSum(nums, target,result, i+1, n-1); //it will be find n2, n3 " {n1, n2, n3}"
        }
        return result;
    }



    private void twoSum(int[] arr, int target, List<List<Integer>> result, int i, int j){
        while(i < j){
            int sum = arr[i] + arr[j];
            if (sum < target){
                i++;
            }else if(sum > target){
                j--;
            }else {
                result.add(Arrays.asList(-target, arr[i], arr[j]));

                while(i < j && arr[i] == arr[i+1]) i++;

                while(i < j && arr[j] == arr[j-1]) j--;

                i++;
                j--;
            }
        }

    }
}