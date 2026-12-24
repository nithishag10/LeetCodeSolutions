class Solution {
    public int majorityElement(int[] nums) {
        Map <Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int greatest=0;
        int x=0;
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>greatest){
                greatest=entry.getValue();
                x=entry.getKey();
            }
        }
        return x;
    }
}