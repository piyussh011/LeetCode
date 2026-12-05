class Solution {
    public int lengthOfLongestSubstring(String s) {
    //     int count=0;
    //   for(int i=0;i<s.length();i++){
    //     for(int j=0;j<s.length();j++){
    //        if(charat(i)!=charat(j)) count++;
    //   } }
         HashSet<Character> set=new HashSet<>();
         int i=0;
         int j=0;
         int maxlen=0;
         int n=s.length();

         while(j<n){
            char ch=s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }else{
                int len=j-i;
                maxlen=Math.max(maxlen,len);
                while(s.charAt(i)!=s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                j++;
            }
         }
         
                int len=j-i;
                maxlen=Math.max(maxlen,len);

              return maxlen;
     }
}