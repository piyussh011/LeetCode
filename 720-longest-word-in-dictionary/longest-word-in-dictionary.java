class Solution {
    public String longestWord(String[] words) {
        HashSet<String> set=new HashSet<>();
        for(String s:words){
            set.add(s);
        }
        String ans="";
        for(String word:words){
           boolean valid=true;
        
        for(int i=1;i<word.length();i++){
            String pre=word.substring(0,i);
            
            if(!set.contains(pre)) {
                valid=false;
                break;
            }
        }   
         if(valid){
            if(word.length()>ans.length() ||( word.length()==ans.length() && word.compareTo(ans)<0)){
                ans=word;
            }
         }
         
        }
        return ans;
    }
}