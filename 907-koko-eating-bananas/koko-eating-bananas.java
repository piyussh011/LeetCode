class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int max=Integer.MIN_VALUE;
        // int sum=0;
        for(int ele:piles){
            max=Math.max(max,ele);
            // sum+=ele;
        }
        int lo=1;
        int hi=max;
        int ans=max;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(val(piles,mid)<=h){
                hi=mid-1;
                ans=mid;
            }else{
                lo=mid+1;
            }
        }   
        return ans;
    
    }
    long val(int[] piles,int mid){
        long h=0;
        for(int ele:piles){
            if(ele%mid==0) h+=ele/mid;
            else h+=(ele/mid)+1;
        }
        return h;
    }
}