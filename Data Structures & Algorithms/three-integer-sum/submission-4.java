class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> triplets = new ArrayList<>();
        
        for (int i = 0; i < nums.length; i++) {
            int a = nums[i];
            if (a > 0) break; // all remaining numbers are positive
            if (i > 0 && nums[i - 1] == a) continue; // skip duplicate values for first number

            int l = i + 1;
            int r = nums.length - 1;
            while (l < r) {
                int threeSum = a + nums[l] + nums[r];
                if (threeSum > 0) {
                    r--;
                } else if (threeSum < 0) {
                    l++;
                } else {
                    triplets.add(Arrays.asList(a, nums[l], nums[r]));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                }
            }
        }

        return triplets;
    }
}
