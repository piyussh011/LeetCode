class Solution {
    public long maxProduct(int[] nums) {
          
         int max1=0;
         int max2=0;

         int n=nums.length;
         for(int i:nums){
            i=Math.abs(i);

            if(max1<i){
                max2=max1;
                max1=i;
               
            }
            else  if(max2<i) max2=i;

         }

         return (long)max1*max2*100000;
    //     int nno=0;
    //     int pno=0;
    //     int idx=0;
    //     int noz=0;
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]==0){
    //             noz++;
    //             idx=i;
    //         }
    //         if(nums[i]<0) nno++;
    //         else pno++;
    //     }
    //     Arrays.sort(nums);
    //     if(noz>=1 && nno%2==0) nums[idx]= -100000;
    //     else  if(noz>=1 && nno%2!=0) nums[idx]= 100000;
    //     else if(nno%2==0) nums[0]=-100000;
    //     else nums[0]=100000;

    //     PriorityQueue<Integer> ar=new PriorityQueue<>((a,b)->Integer.compare(Math.abs(b),Math.abs(a)));
    //     for(int num : nums) {
    //           ar.add(num);
    //     }
    //     long ans=1;
    //     for(int i=0;i<3;i++){
    //         ans*=ar.remove();
    //     }
    //    return ans;
    }
}