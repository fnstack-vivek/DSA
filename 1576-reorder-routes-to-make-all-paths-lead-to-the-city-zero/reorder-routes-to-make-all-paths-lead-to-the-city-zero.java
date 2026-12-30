class Solution {

    public void dfs(int node,
                    ArrayList<ArrayList<Integer>> forward_nbrs,
                    ArrayList<ArrayList<Integer>> backward_nbrs,
                    int[] ans,
                    int[] visited) {

        visited[node] = 1;

        
        for (int nbr : forward_nbrs.get(node)) {

            if (visited[nbr] == 0) {
                ans[0]++;

                dfs(nbr, forward_nbrs, backward_nbrs, ans, visited);
            }
        }

        
        for (int nbr : backward_nbrs.get(node)) {

            if (visited[nbr] == 0) {

                dfs(nbr, forward_nbrs, backward_nbrs, ans, visited);
            }
        }
    }

    public int minReorder(int n, int[][] connections) {

        ArrayList<ArrayList<Integer>> forward_nbrs = new ArrayList<>();
        ArrayList<ArrayList<Integer>> backward_nbrs = new ArrayList<>();

        
        for (int i = 0; i < n; i++) {
            forward_nbrs.add(new ArrayList<>());
            backward_nbrs.add(new ArrayList<>());
        }

        int[] visited = new int[n];

    
        for (int i = 0; i < connections.length; i++) {

            int a = connections[i][0];
            int b = connections[i][1];

            forward_nbrs.get(a).add(b);
            backward_nbrs.get(b).add(a);
        }

        int[] ans = {0};

        dfs(0, forward_nbrs, backward_nbrs, ans, visited);

        return ans[0];
    }
}