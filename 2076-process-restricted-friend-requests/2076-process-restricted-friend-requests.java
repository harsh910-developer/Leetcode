class Solution {
    private static class UnionFind{
        private final int[] parent;
        private final int[] rank;

        public UnionFind(int n){
            parent = new int[n];
            rank = new int[n];
            for(int i=0; i<n; i++){
                parent[i] = i;
            }
        }
        public int find(int x){
            if(parent[x] != x){
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        public void union(int a, int b){
            int ra = find(a);
            int rb = find(b);
            if(ra == rb) return;

            if(rank[ra] < rank[rb]){
                int temp = ra;
                ra = rb;
                rb = temp;
            }
            parent[rb] = ra;
            if(rank[ra] == rank[rb]){
                rank[ra]++;
            }
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];
        for(int i=0; i<requests.length; i++){
            int ru = uf.find(requests[i][0]);
            int rv = uf.find(requests[i][1]);
            if(ru == rv){
                ans[i] = true;
                continue;
            }
            boolean allowed = true;
            for(int[] res : restrictions){
                int rx = uf.find(res[0]);
                int ry = uf.find(res[1]);
                if((rx == rv && ry == ru) || (rx == ru && ry == rv)){
                    allowed = false;
                    break;
                }
            }
            if(allowed){
                uf.union(ru, rv);
                ans[i] = true;
            }else{
                ans[i] = false;
            }
        }
        return ans;
    }
}