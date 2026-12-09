class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            int a = nums[i];
            if (a > 0) break; // all remaining numbers are postive
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            
            int l = i + 1, r = nums.length - 1;
            while (l < r) {
                int b = nums[l];
                int c = nums[r];
                int sum = a + b + c;
                if (sum > 0) {
                    r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    triplets.add(Arrays.asList(a, b, c));
                    l++;
                    r--;
                    while(l < r && nums[l - 1] == nums[l]) {
                        l++;
                    }
                }
            }
        }

        return triplets;
    }
}
