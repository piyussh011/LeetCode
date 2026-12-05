class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int ele=nums[i];
             if(map.containsKey(ele)){
                int fre=map.get(ele);
                map.put(ele,fre+1);
             }else{
                map.put(ele,1);
             }

        }
        int ans=0;
        for(int x:map.keySet()){
            int fre=map.get(x);
            if(fre>1) ans+=fre*(fre-1)/2;
        }
        return ans;
    }
}