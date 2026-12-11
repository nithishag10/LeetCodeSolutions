class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] copy=new int[nums.length];
        int left=0;
        int right=nums.length/2;
        for(int i=0;i<nums.length;i++){
            if(i%2==0 || i==0){
                copy[i]=nums[left];
                left++;
            }
            else{
                copy[i]=nums[right];
                right++;
            }
        }
        return copy;
    }
}