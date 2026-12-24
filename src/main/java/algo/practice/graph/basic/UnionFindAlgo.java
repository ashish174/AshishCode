package algo.practice.graph.basic;

/**
 * Union-Find is typically used for undirected graphs,
 * because it treats the edge as a bidirectional connection, merging the sets containing u and v
 *
 * Very useful for:
 * 1. Counting connected components
 * 2. Cycle detection in undirected graphs
 * 3. Kruskal’s MST
 * 4. Dynamic connectivity
 *
 * Working:
 * When we process an edge (u, v):
 * If u and v are already in the same set, nothing changes
 * If they are in different sets, we merge them and the number of components decreases by 1
 *
 * Approach:
 * 1. Initialize a parent array where each node is its own parent(or value can be -1).
 * 2. Iterate through the edges, and for each edge (u, v):
 *    * Find the roots/representative of u and v using the find method.
 *    * If the roots are the same, it means u and v are already in the same connected component, so return false (no merge).
 *    * Otherwise, merge the two components by setting the parent of one root to the other, and return true (merge happened).
 * 3. Use the find method with path compression to optimize the tree structure.
 *
 * Time Complexity: O(E * α(n)) where E is the number of edges, and α(n) is the inverse Ackermann function (nearly constant).

 */
public class UnionFindAlgo {

    /**
     * union by path compression
     * @param n
     * @param edges
     * @return
     */
    int countConnectedComponent(int n, int[][] edges) {
        if (n == 0 || edges == null || edges.length == 0) {
            return n;
        }
        //To hold n sets
        int[] parent = new int[n];
        //Init parent
        for(int i=0; i<n; i++){
            // init parent as self. You can also init parent as -1, if needed. check DetectCycleInUndirectedGraphUsingDisjointSets
            parent[i] = i;
        }
        //Start by assuming each node is its own component.
        //init numOfComponent as number of vertex as each vertex is a component to start with.
        int numOfComponent = n;
        for(int[] edge: edges){
            if(union(edge[0], edge[1], parent)){
                //merge happened
                numOfComponent--;
            }
        }
        return numOfComponent;
    }


    // Union two nodes
    // Returns true if a merge happened
    // Returns false if both nodes are already in the same component
    boolean union(int u, int v, int[] parent){
        int rootU = findRoot(u, parent);
        int rootV = findRoot(v, parent);
        // Both belong to same cpnnected component
        //We can also find whether cycle exist if income edge [u, v] connects the already connected component
        if(rootU==rootV){
            return false;
        }
        // Merge the two components by attaching one root to the other
        parent[rootV] = rootU;
        // to notify merge happens
        return true;
    }


    /**
   * Find the representative (root) of the set containing x
   *
   * Ex:
   * Parent[] Before:  3 → 2 → 1 → 0            i.e. [0, 0, 1, 2]
   * Parent[] After path compression:           i.e. [0, 0, 0, 0]
   *          3 → 0
   *          2 → 0
   *          1 → 0

   */
    private int findRoot(int u, int[] parent){
        //base case: if parent is self, means you reach the root
        if (parent[u] == u) {
            return u;
        }
        // Find the root, then point this node directly to it.
        // path compression: This flatten the tree, avoiding recalculation
        parent[u] = findRoot(parent[u], parent);
        return parent[u];
    }

    /**
     * Slightly expensive approach
     *
     * Ex:
     * 3 → 2 → 1 → 0
     */
    /*int find(int x, int[] parent) {
        while (parent[x] != x) {
            x = parent[x];
        }
        return x;
    }


      int find(int x, int[] parent) {
        if(parent[x])
        //You climb up the tree until you reach the root.
        //check if parent is not self
        if(parent[x] != x){
            // path compression: This flatten the tree, avoiding recalculation
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
  }

    */

    /**
     * union by rank/size
     * @param n
     * @param edges
     * @return
     */
    public int countConnectedComponentV2(int n, int[][] edges) {
        if (n == 0 || edges == null || edges.length == 0) {
            return n;
        }

        int[] parent = new int[n];
        //size of connected component originating from a particular vertex
        // size[u] is the number of nodes in that u's component.
        int[] size = new int[n];

        // Each node starts in its own component.
        for (int node = 0; node < n; node++) {
            parent[node] = node;
            size[node] = 1;
        }

        int components = n;
        for (int[] edge : edges) {
            if (unionV2(edge[0], edge[1], parent, size)) {
                components--;
            }
        }

        return components;
    }

    private boolean unionV2(int u, int v, int[] parent, int[] size) {
        int rootU = findV2(u, parent);
        int rootV = findV2(v, parent);

        if (rootU == rootV) {
            return false; // Both nodes already belong to the same component.
        }

        // Attach the smaller tree to the larger tree and update the surviving root's size.
        // Attach the smaller tree's root to the larger tree's root to keep paths short.
        // Add the smaller component's size to the surviving root's size.
        if (size[rootU] < size[rootV]) {
            parent[rootU] = rootV;
            size[rootV] += size[rootU];
        } else {
            parent[rootV] = rootU;
            size[rootU] += size[rootV];
        }

        return true;
    }

    private int findV2(int node, int[] parent) {
        while (node != parent[node]) {
            // Point to the grandparent to shorten the path to the root.
            parent[node] = parent[parent[node]];
            node = parent[node];
        }

        return node;
    }
}
