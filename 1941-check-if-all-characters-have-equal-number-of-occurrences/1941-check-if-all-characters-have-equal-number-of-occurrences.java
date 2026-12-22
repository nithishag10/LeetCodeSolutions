class Solution {
    public boolean areOccurrencesEqual(String s) {
        Map <Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        boolean x=true;
        int greatest=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.get(ch)>greatest){
                greatest=map.get(ch);
            }
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.get(ch)!=greatest){
                x=false;
            }
        }
        return x;
    }
}