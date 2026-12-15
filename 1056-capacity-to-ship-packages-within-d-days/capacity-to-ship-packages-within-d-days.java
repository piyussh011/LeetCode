class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length;
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int ele:weights){
            if(max<ele) max=ele;
            sum+=ele;
        }
        int lo=max;
        int hi=sum;
        int ans=-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(cap(mid,weights)<=days) {
                hi=mid-1;
                ans=mid;
            }else{
                lo=mid+1;
            }

        }
        return ans;
    }
    int cap(int mid,int a[]){
        int days=0;
        int c=mid;
        for(int ele:a){
            if(c>=ele) c-=ele;
            else{
                days++;
                c=mid-ele;
            }
        }
        days++;
        return days;
    }
}