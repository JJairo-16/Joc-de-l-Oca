import utils.Getter;
import static utils.ui.Cleaner.clear;
import utils.ui.Prettier;

import utils.game.Board;
import utils.game.Bot;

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

    private boolean useBot = false;

    // #endregion

    // #region Regles
    // * Quantitat de jugadors
    private static final int MIN_PLAYERS_NUMBER = 1;
    private static final int MAX_PLAYERS_NUMBER = 4;

    // * Nom dels jugadors
    private static final int MIN_PLAYER_NAME_LEN = 3;
    private static final int MAX_PLAYER_NAME_LEN = 15;

    // * Cel·les
    private static final int VICTORY_CELL = Board.VICTORY_CELL;

    // #endregion

    public void run() {
        clear();
        Prettier.printTitle("JOC DE L'OCA");
        numberOfPlayers = Getter.getNumberOfPlayers(MIN_PLAYERS_NUMBER, MAX_PLAYERS_NUMBER);

        if (numberOfPlayers < 2) {
            useBot = true;
            numberOfPlayers++;
        }

        play();
    }

    /** Configura i inicia una partida. */
    public void play() {
        clear();

        // * Crear arrays
        // Jugadors
        playerNames = new String[numberOfPlayers];
        positions = new int[numberOfPlayers];

        // Skips
        generalSkips = new int[numberOfPlayers];
        wellSkips = new int[numberOfPlayers];
        reasonOfSkip = new String[numberOfPlayers];

        // * Obtenir nom dels jugadors
        Prettier.printTitle("JUGADORS");
        getNames();
        Prettier.loadPlayers(playerNames);

        // * Obtenir ordre
        clear();
        Prettier.printTitle("SELECCIÓ D'ORDRE");
        int firstPlayer = getFirstPlayer(numberOfPlayers, useBot);

        System.out.printf("Comença %s.%n", Prettier.getPlayerColor(firstPlayer));
        Getter.pause();

        // * Iniciar joc
        clear();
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
        
        int botCache = playerTurn;
        boolean playBot;
        do {
            playBot = (useBot && botCache % 2 == 1);

            boolean updateInEnd = Board.play(playerTurn, turns, playBot); // ? Jugar torn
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
            botCache = (botCache + 1) % 2; // ? Actualitzar la cache del bot

            Getter.pause();
            clear();
        } while (!winner);

        clear();
        System.out.printf("HA GUANYAT %s!!", howWins);
    }

    /** Obtenir el noms (jugadors i bot). */
    private void getNames() {
        if (useBot) {
            playerNames[0] = Getter.getPlayerName(MIN_PLAYER_NAME_LEN, MAX_PLAYER_NAME_LEN, 1, playerNames);
            playerNames[1] = Bot.getName();
            return;
        }

        for (int i = 0; i < numberOfPlayers; i++) {
            playerNames[i] = Getter.getPlayerName(MIN_PLAYER_NAME_LEN, MAX_PLAYER_NAME_LEN, i + 1, playerNames);
        }
    }
}