package graphs;


import java.util.*;


/**
 * An association is organizing an in-kind donation drive to support homeless people during winter nights.
 * They are implementing a new logistics system to aggregate donations without requiring each donor to travel
 * directly to the warehouse.
 * Donors located too far away may transfer their donations to a closer donor,
 * who then forwards them to another donor, and so on, until the donations reach the warehouse.
 * The objective is to plan these transfers so that each donation passes through the minimum possible
 * number of intermediaries, in order to simplify the logistics.
 *
 * The different donors and the warehouse form a network that can be represented as an unweighted graph where
 * there is an edge between node i and node j if donor i can reach donor j.
 * From this graph, the donations paths can be computed by running a breadth-first search from the warehouse node.
 * Consider the example below, where the warehouse is located on node 0.
 *
 *     Original                       BFS
 *      Graph                        Tree
 *
 *    3 -- 4 -- 5                      0
 *    | \  |                          / \
 *    |  \ |         =====>          1   2
 *    2    1 -- 6                  / | \
 *     \  /                       3  4  6
 *      0                            |
 *                                   5
 *
 * Your first task is to implement the `Graph` class, using an adjacency-list representation.
 *
 * Then you should implement the `getPredecessors` method, that performs a breadth-first search in the graph from
 * a designated source.
 * It should return the BFS tree rooted at the source node, encoded as a predecessor array `p` where
 * p[i] correspond to the predecessor of node i in the BFS tree.
 * If the node i has no predecessor (unreachable or source node), p[i] = -1.
 * In the example above p[i] = {-1, 0, 0, 1, 1, 4, 1}.
 *
 *
 */
public class DonationDrive {

        protected static class Graph {

            /**
             * Initializes the graph and build it from the given adjacency matrix.
             * The graph is undirected so the adjacency matrix is symmetric.
             * The matrix contains only 0s and 1s, where 1 indicates the presence of an edge.
             * @param adjacencyMatrix
             */
            public Graph(int[][] adjacencyMatrix) {
                // TODO
            }

            /**
             * @return the number of nodes in the graph.
             */
            public int size() {
                // TODO
                 return 0;

            }

            /**
             * Retrieve the direct neighbors of a given node.
             * @param node the index of the node.
             * @return a set containing the indices of the neighbors.
             */
            public Set<Integer> getNeighbors(int node) {
                // TODO
                 return null;

            }
    }

    /**
     * Performs a Breadth-First Search from the given warehouse node.
     * The time complexity of your implementation should be O(V + E)
     * where V is the number of vertices and E the number of edges in the graph.
     * @param graph the graph
     * @param warehouse the index of the node from which the BFS should be performed.
     * @return the predecessor array of the resulting BFS tree.
     *         For each node i, predecessors[i] is the node from which i
     *         was first discovered during the BFS.
     *         Special cases:
     *         - The predecessor of the warehouse is -1.
     *         - If a node is not reachable from the warehouse, its predecessor is also -1.
     *
     */
    public static int[] getPredecessors(Graph graph, int warehouse) {
        // TODO
         return null;

    }

}
