class Solution {
    public void moveZeroes(int[] nums) {
        int left = 0; // pointing for non-zero element 
        for (int right = 0; right < nums.length; right++){
            if (nums[right] != 0){
                // swap element if the right pointer finds a non-zero 
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++; // move the left pointer forward 
            }
        }
        
    }
}