public class TennisGame1 implements TennisGame {
    private int scorePlayer1 = 0;
    private int scorePlayer2 = 0;
    private final String player1Name;
    private final String player2Name;

    public TennisGame1(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    @Override
    public void wonPoint(String playerName) {
        if (playerName.equals(player1Name)) {
            scorePlayer1++;
        } else {
            scorePlayer2++;
        }
    }

    @Override
    public String getScore() {
        if (isEqualScore()) {
            return equalScoreDescription();
        }
        if (isGamePoint()) {
            return advantageOrWinDescription();
        }
        return standardScoreDescription();
    }

    private boolean isEqualScore() {
        return scorePlayer1 == scorePlayer2;
    }

    private String equalScoreDescription() {
        switch (scorePlayer1) {
            case 0: return "Love-All";
            case 1: return "Fifteen-All";
            case 2: return "Thirty-All";
            default: return "Deuce";
        }
    }

    private boolean isGamePoint() {
        return scorePlayer1 >= 4 || scorePlayer2 >= 4;
    }

    private String advantageOrWinDescription() {
        int diff = scorePlayer1 - scorePlayer2;
        if (diff == 1) return "Advantage " + player1Name;
        if (diff == -1) return "Advantage " + player2Name;
        if (diff >= 2) return "Win for " + player1Name;
        return "Win for " + player2Name;
    }

    private String standardScoreDescription() {
        return getScoreName(scorePlayer1) + "-" + getScoreName(scorePlayer2);
    }

    private String getScoreName(int points) {
        switch (points) {
            case 0: return "Love";
            case 1: return "Fifteen";
            case 2: return "Thirty";
            case 3: return "Forty";
            default: return "";
        }
    }
}