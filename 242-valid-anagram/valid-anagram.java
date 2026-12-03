class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n!=m) return false;
        HashMap<Character,Integer> sp=new HashMap<>();
        HashMap<Character,Integer> tp=new HashMap<>();
        for(int i=0;i<n;i++){
            char cs=s.charAt(i);
            char ct=t.charAt(i);
            if(sp.containsKey(cs)){
                int freq=sp.get(cs);
                sp.put(cs,freq+1);
            }
            else{sp.put(cs,1);}
             if(tp.containsKey(ct)){
                int freq=tp.get(ct);
                tp.put(ct,freq+1);
            }
            else{tp.put(ct,1);}
        }
        // for(char cu:s){
        //     char x=sp.getkey(cu);
        //     int freq1=sp.get(cu);

        //     if(!tp.containskey(x) && freq1!=tp.get(x)) return false;
        // }
        // return true;
         return sp.equals(tp);
    }
}