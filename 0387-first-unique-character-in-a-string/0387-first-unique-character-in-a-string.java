class Solution {
    public int firstUniqChar(String s) {
      Map<Character,Integer> map=new HashMap<>();
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
      }
      int x=0;
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(map.get(ch)==1){
            x=i;
            break;
        }
        x=-1;
      }
      return x;
    }
}