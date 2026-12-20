class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr=new int[2];
        int k=0;
        Map <Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int x=target-nums[i];
            if(map.containsKey(x)){
                arr[k]=i;
                arr[k+1]=map.get(x);
            }
            map.put(nums[i],i);
        }
        return arr;
    }
}