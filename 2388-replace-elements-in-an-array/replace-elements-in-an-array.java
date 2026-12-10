class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
            // map.putkey(operations[i][0]);
            // map.put(operations[i][1]);
        }
        for(int i=0;i<operations.length;i++){
            // int x=map.get();
            // if(nums[i]==x) nums[i]=map.getkey();
            int old=operations[i][0];
            int newo=operations[i][1];
             
             int idx=map.get(old);

             nums[idx]=newo;

             map.remove(old);
             map.put(newo,idx);

        }
        return nums;
    }
}