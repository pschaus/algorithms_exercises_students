package graphs;


import org.javagrader.Grade;
import org.javagrader.GradeFeedback;
import org.javagrader.TestResultStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static graphs.DonationDrive.Graph;
import static graphs.DonationDrive.getPredecessors;
import static org.junit.jupiter.api.Assertions.*;

@Grade
public class DonationDriveTest {


    @Test
    @Grade(value = 2, cpuTimeout = 1, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testGraph() {
        //  0 -- 1 -- 2 -- 4
        //       \   /
        //        \ /
        //         3
        int[][] matrix = {
                {0, 1, 0, 0, 0},
                {1, 0, 1, 1, 0},
                {0, 1, 0, 1, 1},
                {0, 1, 1, 0, 0},
                {0, 0, 1, 0, 0}
        };
        Graph graph = new Graph(matrix);

        assertEquals(2, graph.getNeighbors(3).size());
        assertTrue(graph.getNeighbors(3).contains(1));
        assertTrue(graph.getNeighbors(3).contains(2));

        assertEquals(3, graph.getNeighbors(1).size());
        assertTrue(graph.getNeighbors(1).contains(0));
        assertTrue(graph.getNeighbors(1).contains(2));
        assertTrue(graph.getNeighbors(1).contains(3));

    }

    @Test
    @Grade(value = 2, cpuTimeout = 1, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testGraphComplexity() {
        //  0 -- 1 -- 2 -- 4
        //       \   /
        //        \ /
        //         3
        int[][] matrix = {
                {0, 1, 0, 0, 0},
                {1, 0, 1, 1, 0},
                {0, 1, 0, 1, 1},
                {0, 1, 1, 0, 0},
                {0, 0, 1, 0, 0}
        };

        int n = 1000;
        int[][] largeMatrix = new int[n][n];
        for (int i = 0; i < matrix.length; i++) {
            System.arraycopy(matrix[i], 0, largeMatrix[i], 0, matrix[i].length);
        }

        Graph graph = new Graph(matrix);

        for (int i = 0; i < n; i++) {
            assertEquals(2, graph.getNeighbors(3).size());
            assertTrue(graph.getNeighbors(3).contains(1));
            assertTrue(graph.getNeighbors(3).contains(2));

            assertEquals(3, graph.getNeighbors(1).size());
            assertTrue(graph.getNeighbors(1).contains(0));
            assertTrue(graph.getNeighbors(1).contains(2));
            assertTrue(graph.getNeighbors(1).contains(3));
        }

    }


    @Test
    @Grade(value = 2, cpuTimeout = 1, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testPredecessors1() {
        //    0 -- 1
        //           \
        //            2
        //          /
        //    4 -- 3
        int[][] matrix = {
                {0, 1, 0, 0, 0},
                {1, 0, 1, 0, 0},
                {0, 1, 0, 1, 0},
                {0, 0, 1, 0, 1},
                {0, 0, 0, 1, 0}
        };

        Graph graph = new Graph(matrix);

        int[] predecessors = getPredecessors(graph, 2);
        assertEquals(1, predecessors[0]);
        assertEquals(2, predecessors[1]);
        assertEquals(-1, predecessors[2]);
        assertEquals(2, predecessors[3]);
        assertEquals(3, predecessors[4]);

        predecessors = getPredecessors(graph, 0);
        assertEquals(-1, predecessors[0]);
        assertEquals(0, predecessors[1]);
        assertEquals(1, predecessors[2]);
        assertEquals(2, predecessors[3]);
        assertEquals(3, predecessors[4]);
    }

    @Test
    @Grade(value = 2, cpuTimeout = 1, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testPredecessors2() {
        //  0 -- 1 -- 2 -- 4
        //       \   /
        //        \ /
        //         3
        int[][] matrix = {
                {0, 1, 0, 0, 0},
                {1, 0, 1, 1, 0},
                {0, 1, 0, 1, 1},
                {0, 1, 1, 0, 0},
                {0, 0, 1, 0, 0}
        };
        Graph graph = new Graph(matrix);

        int[] predecessors = getPredecessors(graph, 0);
        assertEquals(-1, predecessors[0]);
        assertEquals(0, predecessors[1]);
        assertEquals(1, predecessors[2]);
        assertEquals(1, predecessors[3]);
        assertEquals(2, predecessors[4]);

        predecessors = getPredecessors(graph, 3);
        assertEquals(1, predecessors[0]);
        assertEquals(3, predecessors[1]);
        assertEquals(3, predecessors[2]);
        assertEquals(-1, predecessors[3]);
        assertEquals(2, predecessors[4]);

        predecessors = getPredecessors(graph, 2);
        assertEquals(1, predecessors[0]);
        assertEquals(2, predecessors[1]);
        assertEquals(-1, predecessors[2]);
        assertEquals(2, predecessors[3]);
        assertEquals(2, predecessors[4]);
    }

    @Test
    @Grade(value = 2, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testPredecessors3() {
        // 3 -- 4
        // | \  |
        // |  \ |
        // 1    2
        //  \  /
        //   0
        int[][] matrix = {
                {0, 1, 1, 0, 0},
                {1, 0, 0, 1, 0},
                {1, 0, 0, 1, 1},
                {0, 1, 1, 0, 1},
                {0, 0, 1, 1, 0}
        };
        Graph graph = new Graph(matrix);

        int[] predecessors = getPredecessors(graph, 0);
        assertEquals(-1, predecessors[0]);
        assertEquals(0, predecessors[1]);
        assertEquals(0, predecessors[2]);
        assertEquals(1, predecessors[3]);
        assertEquals(2, predecessors[4]);

        predecessors = getPredecessors(graph, 3);
        assertTrue(predecessors[0] == 1 || predecessors[0] == 2);
        assertEquals(3, predecessors[1]);
        assertEquals(3, predecessors[2]);
        assertEquals(-1, predecessors[3]);
        assertEquals(3, predecessors[4]);

        predecessors = getPredecessors(graph, 2);
        assertEquals(2, predecessors[0]);
        assertTrue(predecessors[1] == 0 || predecessors[0] == 3);
        assertEquals(-1, predecessors[2]);
        assertEquals(2, predecessors[3]);
        assertEquals(2, predecessors[4]);
    }

    @Test
    @Grade(value = 2, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    @GradeFeedback(message="Your algorithm does not work on a random path graph of 1000 nodes", on=TestResultStatus.FAIL)
    public void testPredecessorsRandomPath() {

        int n = 1000;

        Random random = new Random(42);
        int[] perm = new int[n];
        for (int i = 0; i < n; i++)
            perm[i] = i;
        // shuffle the nodes
        for (int i = 0; i < n; i++) {
            int j = random.nextInt(n);
            int temp = perm[i];
            perm[i] = perm[j];
            perm[j] = temp;
        }

        int[][] matrix = new int[n][n];
        for (int i = 0; i < n-1; i++) {
                matrix[perm[i]][perm[i + 1]] = 1;
                matrix[perm[i + 1]][perm[i]] = 1;
        }

        int [] expectedPredecessors = new int[n];
        expectedPredecessors[perm[0]] = -1;
        for (int i = 1; i < n; i++) {
            expectedPredecessors[perm[i]] = perm[i - 1];
        }

        Graph graph = new Graph(matrix);
        int[] predecessors = getPredecessors(graph, perm[0]);
        assertArrayEquals(expectedPredecessors, predecessors);
    }





}
