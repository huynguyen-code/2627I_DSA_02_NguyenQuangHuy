class Solution {
    public long maxProduct(int[] nums) {
        int p1 = 0;
        long largest = -100001;
        long secondlargest = -100001;
        for (int i = 0; i < nums.length; i++) {
            if (Math.abs(nums[i]) > largest) {
                largest = Math.abs(nums[i]);
                p1 = i;
            }
        }
        for (int j = 0; j < nums.length; j++) {
            if (Math.abs(nums[j]) > secondlargest && j != p1) {
                secondlargest = Math.abs(nums[j]);
            }
        }
        return largest * secondlargest * 100000;
    }
}