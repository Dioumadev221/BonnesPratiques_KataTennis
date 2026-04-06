import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TennisGame1Test {

    @Test
    void testLoveAll() {
        // Arrange
        TennisGame1 game = new TennisGame1("player1", "player2");
        // Act
        String score = game.getScore();
        // Assert
        assertEquals("Love-All", score);
    }

    @Test
    void testFifteenLove() {
        TennisGame1 game = new TennisGame1("player1", "player2");
        game.wonPoint("player1");
        String score = game.getScore();
        assertEquals("Fifteen-Love", score);
    }

    @Test
    void testFifteenAll() {
        TennisGame1 game = new TennisGame1("player1", "player2");
        game.wonPoint("player1");
        game.wonPoint("player2");
        String score = game.getScore();
        assertEquals("Fifteen-All", score);
    }

    @Test
    void testThirtyFifteen() {
        TennisGame1 game = new TennisGame1("player1", "player2");
        game.wonPoint("player1");
        game.wonPoint("player1");
        game.wonPoint("player2");
        String score = game.getScore();
        assertEquals("Thirty-Fifteen", score);
    }
}