package utils.game;

import java.util.Random;

import utils.Getter;
import utils.ui.Prettier;

public class Bot {
    private Bot() {
    }

    // #region Temps d'sleep
    private static final boolean USE_VAR = true;

    // * Get name
    private static final int GET_NAME_TIME = 225;
    private static final int GET_NAME_TIME_VAR = 25;

    // * Roll
    private static final int ROLL_TIME = 420;
    private static final int ROLL_TIME_VAR = 10;
    
    // * Pause
    private static final int PAUSE_TIME = 400;
    private static final int PAUSE_TIME_VAR = 30;

    // #endregion

    // * Noms
    private static String[] names = new String[] {
            "Bot",
            "Ocaneitor :v"
    };

    private static final Random RANDOM = new Random();

    // #region Eines
    /** Realitzar una pausa (en milésimas). */
    private static void sleep(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Obtenir valor entre dos rangs. */
    private static int getBetween(int min, int max) {
        return RANDOM.nextInt(max - min + 1) + min;
    }

    /** Obtenir un valor aleatori entre la variació superior i inferior del valor base. */
    private static int getVar(int base, int vari, boolean useVar) {
        int min = 0;
        int max = 0;
        
        if (useVar) {
            min = base - vari;
            max = base + vari;
        }

        return getBetween(min, max);
    }

    // #endregion

    /** Obtenir un nom aleatori pel bot. */
    public static String getName() {
        String name = names[RANDOM.nextInt(names.length)];
        
        int sleepTime = getVar(GET_NAME_TIME, GET_NAME_TIME_VAR, USE_VAR);
        sleep(sleepTime);

        System.out.printf("Introdueixi el nom del %s, si us plau: %s%n%n", Prettier.getPlayerFormat(1, "jugador 2"),
                name);
        Getter.pause();
        return name;
    }

    /** Simular la pausa per tirar els daus. */
    public static void roll() {
        int sleepTime = getVar(ROLL_TIME, ROLL_TIME_VAR, USE_VAR);
        sleep(sleepTime);
    }

    /** Simular una pausa genèrica. */
    public static void pause() {
        int sleepTime = getVar(PAUSE_TIME, PAUSE_TIME_VAR, USE_VAR);
        sleep(sleepTime);
    }
}
