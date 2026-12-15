class Solution {
    public int largestAltitude(int[] gain) {
        int count=0;
        int highest=0;
        for(int i=0;i<gain.length;i++){
            count=count+gain[i];
            if(count>highest){
                highest=count;
            }
        }
        return highest;
    }
}