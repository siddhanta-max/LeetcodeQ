class Solution {
    public int missingNumber(int[] nums) {
        int N = nums.length;

        for(int i = 0; i < nums.length; i++)
        {
            N ^= i ^ nums[i];
        }
        return N;
    }
}