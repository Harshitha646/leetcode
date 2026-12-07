class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // 'k' tracks the position where the next valid element will be placed.
        // The first two elements are always allowed.
        int k = 2;

        for (int i = 2; i < n; i++) {
            // Since the array is sorted in non-decreasing order, comparing
            // nums[i] with nums[k - 2] checks whether 'nums[i]' already appears
            // twice in the valid prefix.
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}