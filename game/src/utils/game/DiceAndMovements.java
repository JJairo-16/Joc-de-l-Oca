package utils.game;

import java.util.Scanner;
import java.util.Random;

public class DiceAndMovements {
    private DiceAndMovements() {}

    // #region Regles
    // * Nombres dels daus
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 6;

    // #endregion

    // * Eines
    private static Scanner scanner = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    // #region Mètodes públics
    /** Tira un dau. */
    public static int roll() {
        return RANDOM.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
    }

    public static void pressToRoll() {
        System.out.print("Prem enter per tirar el/s dau/s... ");
        scanner.nextLine();
        System.out.println();
    }

    // #endregion

}
