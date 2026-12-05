class Solution {
    public int[] runningSum(int[] nums) {
        int sum=0;
        int left=0;
        int right=0;
        while(left<nums.length){
            sum=sum+nums[right];
            right++;
            nums[left]=sum;
            left++;
        }
        return nums;
    }
}