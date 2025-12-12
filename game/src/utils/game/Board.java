package utils.game;

import static utils.ui.Ansi.*;
import utils.ui.Prettier;

public class Board {
    private Board() {
    }

    // * Regles
    public static final int VICTORY_CELL = 63;
    private static final String INITIAL_JUMP_MSG = "De dau a dau i tir perquè m'ha tocat.";

    // * Informació dels jugadors
    private static String[] playerNames;
    private static int[] positions;
    private static int[] generalSkips;
    private static int[] wellSkips;
    private static String[] reasonOfSkip;
    private static int[] turnNumbers;

    /**
     * Carrega les dades dels jugadors.
     * 
     * @param playerNamesInput  → Noms dels jugadors.
     * @param positionsInput    → Posicions dels jugadors.
     * @param generalSkipsInput → Torns d'skip genèrics dels jugadors.
     * @param wellSkipsInput    → Torns d'skip de pou dels jugadors.
     * @param firstPlayer       → Torn del primer jugador.
     */
    public static void loadData(String[] playerNamesInput, int[] positionsInput, int[] generalSkipsInput,
            int[] wellSkipsInput, String[] reasonOfSkipInput, int firstPlayer) {
        playerNames = playerNamesInput;
        positions = positionsInput;
        generalSkips = generalSkipsInput;
        wellSkips = wellSkipsInput;
        reasonOfSkip = reasonOfSkipInput;

        int numberOfPlayers = playerNamesInput.length;
        turnNumbers = new int[numberOfPlayers];
        for (int i = 0; i < numberOfPlayers; i++) {
            turnNumbers[i] = (i + firstPlayer + 2) % numberOfPlayers + 1; // ? Obtindre el nombre de torn
        }

        SpecialCelsExecuter.loadData(positionsInput, generalSkipsInput, wellSkipsInput, reasonOfSkipInput);
    }

    /**
     * Juga el torn del jugador per l'índex.
     * 
     * @param playerIdx → Índex del jugador.
     * @param turns     → Torn actual.
     */
    public static boolean play(int playerIdx, int turns, boolean playBot) {
        boolean updateInEnd = true;
        showPlayerInfo(playerIdx, Prettier.getPlayerColor(playerIdx));

        // * Calcular skips
        int generalSkip = generalSkips[playerIdx];
        int wellSkip = wellSkips[playerIdx];
        int skips = generalSkip + wellSkip;

        // * Ometre torn
        if (skips > 0) {
            generalSkips[playerIdx] = rest(generalSkip);
            wellSkips[playerIdx] = rest(wellSkip);

            String skipText = (skips > 1) ? "s" : "";

            System.out.printf(
                    "%s ha perdut el torn per %s (%s%s%s)",
                    Prettier.getPlayerColor(playerIdx),
                    reasonOfSkip[playerIdx],
                    ORANGE,
                    skips + " torn" + skipText + " restant" + skipText,
                    RESET);
            return true;
        }

        // * Jugar torn
        int moves = 1;
        boolean wins = false;

        do {
            press(playBot);
            int cel = positions[playerIdx];

            positions[playerIdx] = updatePosition(cel, turns, playerNames.length);
            updateInEnd = SpecialCelsExecuter.executeSpecialCel(playerIdx);
            moves += SpecialCelsExecuter.getExtraMoves(playerIdx);
            moves--;

            wins = positions[playerIdx] == VICTORY_CELL;
            if (wins) {
                continue;
            }

            if (moves > 0) {
                System.out.println();

                if (updateInEnd) {
                    System.out.printf("Casella en la que està %s: %d%n%n", Prettier.getPlayerColor(playerIdx),
                            positions[playerIdx]);
                }
            }
        } while (moves > 0 && !wins);

        return updateInEnd;
    }

    /**
     * Juga el torn del jugador per l'índex.
     * 
     * @param playerIdx → Índex del jugador.
     * @param turns     → Torn actual.
     */
    public static boolean play(int playerIdx, int turns) {
        return play(playerIdx, turns, false);
    }

    private static void showPlayerInfo(int idx, String name) {
        String i = Prettier.getPlayerFormat(idx, "" + turnNumbers[idx] + ".");
        System.out.printf("%s Torn de %s:%n%n", i, name);
    }

    /** Tira el dau i actualitza la posició del jugador. */
    private static int updatePosition(int cel, int turns, int numberOfPlayer) {
        int n1 = DiceAndMovements.roll();
        System.out.printf("Primer dau: %d.%n", n1);

        int n2 = 0;
        if (cel < 60) {
            n2 = DiceAndMovements.roll();
            System.out.printf("Segon dau: %d.%n", n2);
        }

        int sum = n1 + n2;

        // * Tir impulsat inicial.
        if (turns < numberOfPlayer && sum == 9) {
            if (n1 == 3 || n1 == 6) {
                System.out.println();
                Prettier.mecaWrite(INITIAL_JUMP_MSG);
                System.out.println();
                return 26;
            }

            if (n1 == 4 || n1 == 5) {
                System.out.println();
                Prettier.mecaWrite(INITIAL_JUMP_MSG);
                System.out.println();
                return 53;
            }
        }

        // * Corregir valor dels daus.
        cel += sum;
        if (cel > VICTORY_CELL) {
            cel += (VICTORY_CELL - cel);
        }

        return cel;
    }

    private static int rest(int input) {
        if (input > 0) {
            input--;
        }

        return input;
    }

    /** Realitza la pausa per tirar els daus. */
    private static void press(boolean playBot) {
        if (playBot) {
            Bot.roll();
        } else {
            DiceAndMovements.pressToRoll();
        }
    }
}
