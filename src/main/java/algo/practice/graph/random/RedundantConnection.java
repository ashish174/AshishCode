package algo.practice.graph.random;

/**
 * You are given a connected undirected graph with n nodes labeled from 1 to n. Initially,
 * it contained no cycles and consisted of n-1 edges.
 *
 * We have now added one additional edge to the graph. The edge has two different vertices chosen from 1 to n,
 * and was not an edge that previously existed in the graph.
 *
 * The graph is represented as an array edges of length n where edges[i] = [a_i, b_i]
 * represents an edge between nodes a_i and b_i in the graph.
 *
 * Return an edge that can be removed so that the graph is still a connected non-cyclical graph.
 * If there are multiple answers, return the edge that appears last in the input edges.
 *
 *
 * Example 1:
 * Input: edges = [[1,2],[1,3],[3,4],[2,4]]
 * Output: [2,4]
 *
 *
 * Example 2:
 * Input: edges = [[1,2],[1,3],[1,4],[3,4],[4,5]]
 * Output: [3,4]
 *
 * Constraints:
 * n == edges.length
 * 3 <= n <= 1000
 * 1 <= edges[i][0] < edges[i][1] <= edges.length
 * There are no repeated edges and no self-loops in the input.
 *
 * Hint: Can be done using union find,
 * For an adge, when you try to merge but both node belong to same set/component, then it will be a redundant edge.
 *
 */
public class RedundantConnection {
    public int[] findRedundantConnection(int[][] edges) {
        if(edges==null|| edges.length==0){
            return new int[0];
        }
        int numOfVertices = edges.length;
        //vertices start from 1
        int[] parent = new int[numOfVertices+1];

        for(int u=1; u < parent.length; u++){
            parent[u] = u;
        }
        for(int[] edge : edges){
            int root1 = findRoot(edge[0], parent);
            int root2 = findRoot(edge[1], parent);
            if(root1==root2){
                return edge;
            } else{
                union(root1, root2, parent);
            }
        }
        return new int[0];
    }

    private int findRoot(int u, int[] parent){
        if (parent[u] == u) {
            return u;
        }
        // Find the root, then point this node directly to it.
        parent[u] = findRoot(parent[u], parent);
        return parent[u];
    }

    private void union(int root1, int root2, int[] parent){
        parent[root1]= root2;
    }
}
