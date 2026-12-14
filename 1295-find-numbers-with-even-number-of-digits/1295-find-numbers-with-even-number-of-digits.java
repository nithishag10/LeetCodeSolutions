class Solution {
    public int findNumbers(int[] nums) {
        int[] count=new int[nums.length];
        int even=0;
        for(int i=0;i<nums.length;i++){
            int c=0;
            while(nums[i]>0){
                c++;
                nums[i]=nums[i]/10;
            }
            count[i]=c;
        }
        for(int i=0;i<nums.length;i++){
            if(count[i]%2==0){
                even++;
            }
        }
        return even;
    }
}