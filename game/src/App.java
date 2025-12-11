import utils.Getter;
import utils.ui.Cleaner;
import utils.ui.Prettier;

import utils.game.Board;
import static utils.game.DiceAndMovements.getFirstPlayer;

public class App {
    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    // #region Propietats
    private int numberOfPlayers;
    private String[] playerNames;
    private int[] positions;

    private int[] generalSkips;
    private int[] wellSkips;
    private String[] reasonOfSkip;

    // #endregion

    // #region Regles
    // * Quantitat de jugadors
    private static final int MIN_PLAYERS_NUMBER = 2;
    private static final int MAX_PLAYERS_NUMBER = 4;

    // * Nom dels jugadors
    private static final int MIN_PLAYER_NAME_LEN = 3;
    private static final int MAX_PLAYER_NAME_LEN = 15;

    // * Cel·les
    private static final int VICTORY_CELL = Board.VICTORY_CELL;

    // #endregion

    public void run() {
        Cleaner.clear();
        Prettier.printTitle("JOC DE L'OCA");
        numberOfPlayers = Getter.getNumberOfPlayers(MIN_PLAYERS_NUMBER, MAX_PLAYERS_NUMBER);
        play();
    }

    /** Configura i inicia una partida. */
    public void play() {
        Cleaner.clear();

        // * Crear arrays
        playerNames = new String[numberOfPlayers];
        positions = new int[numberOfPlayers];

        generalSkips = new int[numberOfPlayers];
        wellSkips = new int[numberOfPlayers];
        reasonOfSkip = new String[numberOfPlayers];

        // * Obtenir nom dels jugadors
        Prettier.printTitle("JUGADORS");
        for (int i = 0; i < numberOfPlayers; i++) {
            playerNames[i] = Getter.getPlayerName(MIN_PLAYER_NAME_LEN, MAX_PLAYER_NAME_LEN, i + 1, playerNames);
        }
        Prettier.loadPlayers(playerNames);

        // * Obtenir ordre
        Cleaner.clear();
        Prettier.printTitle("SELECCIÓ D'ORDRE");
        int firstPlayer = getFirstPlayer(numberOfPlayers);

        System.out.printf("Comença %s.%n", Prettier.getPlayerColor(firstPlayer));
        Getter.pause();

        // * Iniciar joc
        Cleaner.clear();
        gameLoop(firstPlayer);
    }

    private void gameLoop(int howStartIdx) {
        // * Carregar dades
        boolean winner = false;
        int turns = 0;
        String howWins = "";

        // Carregar informació dels jugadors
        Board.loadData(playerNames, positions, generalSkips, wellSkips, reasonOfSkip, howStartIdx);

        // ! Cicle del joc
        int playerTurn = howStartIdx;
        do {
            boolean updateInEnd = Board.play(playerTurn, turns); // ? Jugar torn
            turns++;

            // * Finalitzar en cas de guanyador
            winner = positions[playerTurn] == VICTORY_CELL;
            if (winner) {
                howWins = Prettier.getPlayerColor(playerTurn);
                continue;
            }

            // * Mostrar resultats del cicle
            if (updateInEnd) {
                System.out.printf("Casella en la que està %s: %d%n%n", Prettier.getPlayerColor(playerTurn),
                        positions[playerTurn]);
            }

            playerTurn = (playerTurn + 1) % numberOfPlayers; // ? Passa torn dins el cicle

            Getter.pause();
            Cleaner.clear();
        } while (!winner);

        Cleaner.clear();
        System.out.printf("HA GUANYAT %s!!", howWins);
    }
}