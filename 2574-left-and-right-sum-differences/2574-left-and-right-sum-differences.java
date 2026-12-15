class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] arr=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int sumleft=0;
            int sumright=0;
            for(int l=0;l<i;l++){
                sumleft=sumleft+nums[l];
            }
            for(int r=nums.length-1;r>i;r--){
                sumright=sumright+nums[r];
            }
            arr[i]=Math.abs(sumleft-sumright);
        }
        return arr;
    }
}