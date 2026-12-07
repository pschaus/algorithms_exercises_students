package sorting;

import org.javagrader.Grade;
import org.javagrader.GradeFeedback;
import org.javagrader.TestResultStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for WorldCupLeaderboard.
 *
 * Grading breakdown (total 10 points):
 *   ── RemoveLeader + Sink Correctness (30%) + Complexity (20%) ─ 5 pts ────────
 *   testRemoveLeaderCorrectness    3 pts
 *   testRemoveLeaderComplexity     2 pts
 *   ── UpdateScore Correctness (30%) + Complexity (20%) ── 5 pts ────────
 *   testUpdateScoreCorrectness    3 pts
 *   testUpdateScoreComplexity     2 pts
 *
 */
@Grade
public class WorldCupLeaderboardTest {

    // ══════════════════════════════════════════════════════════════════
    // RemoveLeader + Sink correctness (3 pts)
    // ══════════════════════════════════════════════════════════════════

    @Test
    @Grade(value = 3, cpuTimeout = 1, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    @GradeFeedback(message = "removeLeader is incorrect (fails to properly sink elements or update structures)", on = TestResultStatus.FAIL)
    public void testRemoveLeaderCorrectness() {
        WorldCupLeaderboard board = new WorldCupLeaderboard(4);
        board.insert("France",    10);
        board.insert("Spain",      4);
        board.insert("Argentina",  2);
        board.insert("Morocco",    1);
        
        // Verify duplicate insertion throws IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> board.insert("France", 5), "Should throw IllegalArgumentException when inserting existing team");

        assertEquals("France", board.leader());
        
        // Remove the leader
        assertEquals("France", board.removeLeader()); 
        assertEquals("Spain", board.leader());
        assertEquals(4, board.leaderScore());
        assertEquals(3, board.size());
        
        // Remove the rest
        assertEquals("Spain", board.removeLeader());
        assertEquals("Argentina", board.removeLeader());
        assertEquals("Morocco", board.leader());
        assertEquals(1, board.leaderScore());
        assertEquals("Morocco", board.removeLeader());
        assertNull(board.leader());
        assertEquals(0, board.size());
        
        // Empty board
        assertNull(board.removeLeader());
    }

    // ══════════════════════════════════════════════════════════════════
    // UpdateScore correctness (3 pts)
    // ══════════════════════════════════════════════════════════════════

    @Test
    @Grade(value = 3, cpuTimeout = 1, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    @GradeFeedback(message = "updateScore is incorrect. Check that it correctly delegates to swim and sink.", on = TestResultStatus.FAIL)
    public void testUpdateScoreCorrectness() {
        WorldCupLeaderboard board = new WorldCupLeaderboard(8);
        board.insert("France",    10);
        board.insert("Argentina", 20);
        board.insert("Morocco",   30);
        board.insert("Spain",     40);

        assertEquals("Spain", board.leader());
        assertEquals(40, board.leaderScore()); 
        
        board.updateScore("France", 45); // France -> 45
        assertEquals("France", board.leader());
        assertEquals(45, board.leaderScore()); 
        
        board.updateScore("Argentina", 46); // Argentina -> 46
        assertEquals("Argentina", board.leader());
        assertEquals(46, board.leaderScore());
        
        board.updateScore("Argentina", 25); // Argentina -> 25 (Leader reverts to France at 45)
        assertEquals("France", board.leader());
        assertEquals(45, board.leaderScore());
        
        board.updateScore("France", 5); // France -> 5 (Leader reverts to Spain at 40)
        assertEquals("Spain", board.leader());
        assertEquals(40, board.leaderScore());
        
        board.updateScore("Morocco", 50); // Morocco -> 50
        assertEquals("Morocco", board.leader());
        assertEquals(50, board.leaderScore());
        
        board.updateScore("Spain", 55); // Spain -> 55
        assertEquals("Spain", board.leader());
        assertEquals(55, board.leaderScore());
    }

    // ══════════════════════════════════════════════════════════════════
    // Hidden tests (Complexity) - 4 pts
    // ══════════════════════════════════════════════════════════════════

}
