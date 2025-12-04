import utils.Getter;
import utils.ui.Cleaner;

public class App {
    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    // #region Propietats
    private int numberOfPlayers;
    private String[] playerNames;
    private int[] positions;

    // #endregion

    // #region Regles
    private static final int MIN_PLAYERS_NUMBER = 2;
    private static final int MAX_PLAYERS_NUMBER = 4;

    private static final int MIN_PLAYER_NAME_LEN = 3;
    private static final int MAX_PLAYER_NAME_LEN = 15;

    private static final int VICTORY_CELL = 63;

    // #endregion

    public void run() {
        Cleaner.clear();
        System.out.println("== jOC DE L'OCA ==");
        numberOfPlayers = Getter.getNumberOfPlayers(MIN_PLAYERS_NUMBER, MAX_PLAYERS_NUMBER);
        play();
    }

    public void play() {
        Cleaner.clear();
        playerNames = new String[numberOfPlayers];
        positions = new int[numberOfPlayers];
        
        System.out.println("== JUGADORS ==");
        for (int i = 0; i < numberOfPlayers; i++) {
            playerNames[i] = Getter.getPlayerName(MIN_PLAYER_NAME_LEN, MAX_PLAYER_NAME_LEN, i+1, playerNames);
        }
    }
}