class Solution {
    public int countKDifference(int[] nums, int k) {
        HashMap<Integer,Integer> set =new HashMap<>();
        int count=0;
        for(int ele :nums){
             count+=set.getOrDefault(ele - k, 0);
             count+=set.getOrDefault(ele+k,0);
           
           set.put(ele, set.getOrDefault(ele, 0) + 1);
        }
        return count;
    }
}