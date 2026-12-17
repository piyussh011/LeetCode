class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        int count=0;
         boolean[] vis=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
            bsf(i,vis,isConnected);
            count++;
            }
        }
        return count;
    }
    public void bsf(int i,boolean vis[],int[][] a){
        int n=a.length;
        vis[i]=true;
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        while(q.size()>0){
            int x=q.remove();
            for(int j=0;j<n;j++){
                if(a[x][j]==1&&!vis[j]){
                    q.add(j);
                    vis[j]=true;
                }
            }
        }

    }
}