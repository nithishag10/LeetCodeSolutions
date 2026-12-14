class Solution {
    public int maximumWealth(int[][] accounts) {
        int k=0;
        int highest=0;
        for(int i=0;i<accounts.length;i++){
            int add=0;
            for(int j=0;j<accounts[i].length;j++){
                add=add+accounts[i][j];
            }
            if(add>highest){
                highest=add;
            }
        }
        return highest;
    }
}