import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TennisTest {

    @ParameterizedTest
    @CsvSource({
            "0,0, Love-All",
            "1,0, Fifteen-Love",
            "1,1, Fifteen-All",
            "2,1, Thirty-Fifteen",
            "3,3, Deuce",
            "4,3, Advantage player1",
            "4,2, Win for player1",
            "2,4, Win for player2"
    })
    void testAllScores(int p1, int p2, String expectedScore) {
        TennisGame game = new TennisGame1("player1", "player2");
        for (int i = 0; i < p1; i++) game.wonPoint("player1");
        for (int i = 0; i < p2; i++) game.wonPoint("player2");
        assertEquals(expectedScore, game.getScore());
    }
}