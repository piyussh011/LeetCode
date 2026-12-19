class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination) return true;
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            List<Integer> ls=new ArrayList<>();
            adj.add(ls);
        }
        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        boolean[] vis=new boolean[n];
        vis[source]=true;
        // vis[destination]=true;
        bfs(adj,vis,source,destination);
       return vis[destination];      
    }
    void bfs(List<List<Integer>> adj,boolean[] vis,int s,int end){
        Queue<Integer> q=new LinkedList<>();
        q.add(s);
        while(!q.isEmpty()){
            int x=q.remove();
            for(int ele:adj.get(x)){
                if(!vis[ele]){
                    q.add(ele);
                    vis[ele]=true;
                    if(ele==end) return;
                }
            }
        }
    }
}