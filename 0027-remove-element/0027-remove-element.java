class Solution {
    public int removeElement(int[] nums, int val) {
        int left = 0; // Tracks the position for the next valid element

        for (int right = 0; right < nums.length; right++) {
            // Only copy/keep elements that are NOT equal to val
            if (nums[right] != val) {
                nums[left] = nums[right];
                left++;
            }
        }

        // 'left' now equals the exact count of elements != val
        return left;
    }
}
