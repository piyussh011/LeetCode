class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n=arr.length;
        int[] nsl=new int[n];
        int[] nsr=new int[n];
        
        for(int i=0;i<n;i++){
            nsl[i]=-1;
            nsr[i]=n;
        }
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            nsl[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
         st.clear();
         for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            nsr[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
          long ans = 0;

        for (int i = 0; i < n; i++) {
            long left = i - nsl[i];
            long right = nsr[i] - i;

            ans = (ans + (long) arr[i] * left * right) % 1000000007;
        }

        return (int) ans;

    }
}