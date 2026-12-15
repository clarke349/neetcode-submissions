class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int tallestFromLeft = 0;    // tallest bar seen so far from the left side
        int tallestFromRight = 0;   // tallest bar seen so far from the right side
        int totalWater = 0;

        // Water above a bar = min(tallest on its left, tallest on its right) - its height.
        // Key trick: always process the side with the SHORTER wall.
        // The shorter wall is the limit, so we already know that bar's water level,
        // even without knowing everything on the far side.
        while (left < right) {
            if (height[left] < height[right]) {
                // The left side is the limit: water at `left` depends only on tallestFromLeft.
                tallestFromLeft = Math.max(tallestFromLeft, height[left]);
                totalWater += tallestFromLeft - height[left];
                left++;
            } else {
                // The right side is the limit: water at `right` depends only on tallestFromRight.
                tallestFromRight = Math.max(tallestFromRight, height[right]);
                totalWater += tallestFromRight - height[right];
                right--;
            }
        }
        return totalWater;
    }
}