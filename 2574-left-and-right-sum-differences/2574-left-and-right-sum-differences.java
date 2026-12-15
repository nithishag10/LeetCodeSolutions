class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] arr=new int[nums.length];
        int totalsum=0;
        int leftsum=0;
        int rightsum=0;
        for(int i=0;i<nums.length;i++){
            totalsum=totalsum+nums[i];
        }
        for(int i=0;i<nums.length;i++){
            rightsum=totalsum-leftsum-nums[i];
            arr[i]=Math.abs(leftsum-rightsum);
            leftsum=leftsum+nums[i];
        }
        return arr;
    }
}