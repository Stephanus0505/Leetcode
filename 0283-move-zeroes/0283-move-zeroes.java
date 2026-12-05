class Solution {
    public void moveZeroes(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int left = 0;
        int right = 1;

        while (right < nums.length) {
            if (nums[left] != 0) {
                left++;
                if (right <= left) {
                    right = left + 1;
                }
            } else if (nums[right] != 0) {
                // nums[left] is guaranteed to be 0 here, and nums[right] is non-zero
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right++;
            } else {
                // Both nums[left] == 0 and nums[right] == 0
                right++;
            }
        }
    }
}