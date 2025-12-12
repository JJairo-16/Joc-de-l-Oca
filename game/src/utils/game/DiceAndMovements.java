package utils.game;

import java.util.Scanner;
import utils.ui.Prettier;

import java.util.Random;
import static utils.ArrayMethods.*;

public class DiceAndMovements {
    private DiceAndMovements() {
    }

    // #region Regles
    // * Nombres dels daus
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 6;

    private static final boolean CHEATED_MODE = false;
    private static int cheatedCache = 0;
    private static final int CHEATED_NUMBER_1 = 6;
    private static final int CHEATED_NUMBER_2 = 0;

    // #endregion

    // * Eines
    private static Scanner scanner = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    // #region Mètodes públics
    /** Tira un dau. */
    public static int roll() {
        if (CHEATED_MODE) {
            cheatedCache++;

            if (cheatedCache % 2 == 0) {
                return CHEATED_NUMBER_1;
            } else {
                return CHEATED_NUMBER_2;
            }
        }

        return RANDOM.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
    }

    /** Tira un dau. */
    public static int rollWithoutDebug() {
        return RANDOM.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
    }

    public static void pressToRoll() {
        System.out.print("Prem enter per tirar el/s dau/s... ");
        scanner.nextLine();
        System.out.println();
    }

    // #endregion

    // #region Primer torn
    public static int getFirstPlayer(int numberOfPlayers, boolean useBot) {
        int[] players = new int[numberOfPlayers];
        for (int i = 0; i < numberOfPlayers; i++) {
            players[i] = i;
        }

        return getFirstPlayer(players, useBot);
    }

    private static int getFirstPlayer(int[] players, boolean useBot) {
        int[] rolls = new int[players.length];

        for (int i = 0; i < players.length; i++) {
            String temp = Prettier.getPlayerFormat(i, "-");
            System.out.printf("%s %s %s%n", temp, Prettier.getPlayerColor(i), temp);

            press((useBot && i % 2 == 1));
            int number = DiceAndMovements.rollWithoutDebug();
            
            rolls[i] = number;
            System.out.printf("%s ha tret un %d%n%n", Prettier.getPlayerColor(i), number);
        }

        int max = getMax(rolls);

        int[] tieIdx = countAndGetIndex(rolls, max);

        if (tieIdx.length == 1) {
            int playersIdx = tieIdx[0];
            return players[playersIdx];
        }

        int[] newPlayers = new int[tieIdx.length];
        for (int i = 0; i < tieIdx.length; i++) {
            newPlayers[i] = players[tieIdx[i]];
        }

        System.out.printf("Empat de %d, tornarán a jugar els jugadors que haguin empatat.%n", max);

        return getFirstPlayer(newPlayers, useBot);
    }

    private static void press(boolean useBot) {
        if (useBot) {
            Bot.roll();
        } else {
            DiceAndMovements.pressToRoll();
        }
    }

    // #endregion
}
