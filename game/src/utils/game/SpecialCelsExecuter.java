package utils.game;

import static utils.ArrayMethods.*;

import static utils.ui.Ansi.*;
import utils.ui.Prettier;

public class SpecialCelsExecuter {
    private SpecialCelsExecuter() {
    }

    // * Informació dels jugadors
    private static int[] positions;
    private static int[] generalSkips;
    private static int[] wellSkips;
    private static String[] reasonOfSkip;

    /**
     * Carrega les dades dels jugadors.
     * 
     * @param playerNamesInput  → Noms dels jugadors.
     * @param positionsInput    → Posicions dels jugadors.
     * @param generalSkipsInput → Torns d'skip genèrics dels jugadors.
     * @param wellSkipsInput    → Torns d'skip de pou dels jugadors.
     */
    public static void loadData(int[] positionsInput, int[] generalSkipsInput, int[] wellSkipsInput,
            String[] reasonOfSkipInput) {
        positions = positionsInput;
        generalSkips = generalSkipsInput;
        wellSkips = wellSkipsInput;
        reasonOfSkip = reasonOfSkipInput;
    }

    // #region Cel·les
    // * Oca
    private static int[] gooseCels = new int[] { 5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59, 63 };

    private static final int GOOSE_EXTRA_MOVES = 1;

    private static final String GOOSE_NAME = BOLD + CYAN + "OCA!!" + RESET;
    private static final String GOOSE_MSG = "D'oca a oca i tir perquè em toca.\n";

    // * Pont
    private static int[] bridgeCels = new int[] { 6, 12 };

    private static final int BRIDGE_EXTRA_MOVES = 1;

    private static final String BRIDGE_NAME = BOLD + BLUE + "Pont" + RESET;
    private static final String BRIDGE_MSG = "De pont a pont i tir perquè em porta el corrent.\n";

    // * Fonda
    private static int[] innCels = { 19 };

    private static final int INN_SKIP_SIZE = 1;
    private static final String INN_REASON = "s'ha caigut en la fonda";

    private static final String INN_NAME = BOLD + RED + "Fonda" + RESET;
    private static final String INN_MSG = "%s es queda " + INN_SKIP_SIZE + " torn sense tirar.%n";

    // * Pou
    private static int[] wellCels = { 31 };

    private static final int WELL_SKIP_SIZE = 2;
    private static final String WELL_REASON = "s'ha caigut al pou";

    private static final String WELL_NAME = BOLD + RED + "Pou" + RESET;
    private static final String WELL_MSG = "%s es queda " + WELL_SKIP_SIZE + " torns sense tirar.%n";

    // * Laberint
    private static int[] mazeCels = new int[] { 42 };

    private static final int MAZE_RETURN_CEL = 39;

    private static final String MAZE_NAME = BOLD + ORANGE + "Laberint" + RESET;
    private static final String MAZE_MSG = "%s s'ha perdut i ha acabat en la cel·la" + MAZE_RETURN_CEL + ".%n";

    // * Presó
    private static int[] prisonCels = new int[] { 52 };

    private static final int PRISON_SKIP_SIZE = 3;
    private static final String PRISON_REASON = "ha sigut arrestat per error, " + PRISON_SKIP_SIZE + " torns sense tirar.%n";

    private static final String PRISON_NAME = BOLD + RED + "La presó" + RESET;
    private static final String PRISON_MSG = "%s es queda " + PRISON_SKIP_SIZE + " torns sense tirar.%n";
    
    // * Mort
    private static int[] deathCels = new int[] { 58 };

    private static final int DEATH_RETURN_CEL = 39;

    private static final String DEATH_NAME = BOLD + ORANGE + "La mort" + RESET;
    private static final String DEATH_MSG = "%s ha mort; tindrà de tornar a començar. :(%n";

    // * General
    private static int[][] celTypes = new int[][] {
            gooseCels,
            bridgeCels,
            innCels,
            wellCels,
            mazeCels,
            prisonCels,
            deathCels
    };

    private static String[] celNames = new String[] {
            GOOSE_NAME,
            BRIDGE_NAME,
            INN_NAME,
            WELL_NAME,
            MAZE_NAME,
            PRISON_NAME,
            DEATH_NAME
    };

    private static int[] extraMoves = new int[] {
            0, // ? Cel·la normal
            GOOSE_EXTRA_MOVES,
            BRIDGE_EXTRA_MOVES,
            0, // ? Fonda
            0, // ? Pou
            0, // ? Laberint
            0, // ? Presó
            0 // ? Mort
    };

    // #endregion

    /** Executa la casella especial. */
    public static boolean executeSpecialCel(int playerIdx) {
        int cel = positions[playerIdx];
        int type = getSpecialCelType(cel);
        System.out.println();

        boolean update = true;
        if (type > 0) {
            specialMsg(cel, celNames[type - 1]);
        }

        switch (type) {
            case 1:
                executeGooseCel(playerIdx);
                break;

            case 2:
                executeBridgeCel(playerIdx);
                break;

            case 3:
                executeInnCel(playerIdx);
                update = false;
                break;

            case 4:
                executeWellCel(playerIdx);
                update = false;
                break;

            case 5:
                executeMazeCel(playerIdx);
                update = false;
                break;
            
            case 6:
                executePrisonCel(playerIdx);
                update = false;
                break;
            
            case 7:
                executeDeathCel(playerIdx);
                update = false;
                break;

            default:
                break;
        }

        return update;

    }

    /** Actualitza els moviments. */
    public static int getExtraMoves(int playerIdx) {
        int cel = positions[playerIdx];
        int type = getSpecialCelType(cel);

        if (type < 0 || type >= extraMoves.length) {
            return 0;
        }

        return extraMoves[type];

    }

    /**
     * Mostra la cel·la especial en la que ha caigut.
     * 
     * @param name → Nom de la cel·la.
     * @param cel  → Nombre de la cel·la.
     */
    private static void specialMsg(int cel, String name) {
        System.out.printf("%d: %s ", cel, name);

        try {
            Thread.sleep(250);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println();
    }

    /** Obtenir el tipus de cel·la. */
    private static int getSpecialCelType(int cel) {
        for (int i = 0; i < celTypes.length; i++) {
            if (intContains(celTypes[i], cel)) {
                return i + 1;
            }
        }

        return 0;
    }

    // #region Lògica de les cel·les especials
    // * Oca
    /** Executa la lògica de la oca. */
    private static void executeGooseCel(int playerIdx) {
        int pos = positions[playerIdx];

        int idx = getIntIdx(gooseCels, pos);
        if (idx < 0 || idx == gooseCels.length - 1) {
            return;
        }

        pos = gooseCels[idx + 1];

        Prettier.mecaWrite(GOOSE_MSG);
        positions[playerIdx] = pos;
    }

    // * Pont
    /** Executa la lògica del pont. */
    private static void executeBridgeCel(int playerIdx) {
        int pos = positions[playerIdx];

        int idx = getIntIdx(bridgeCels, pos);
        if (idx < 0) {
            return;
        }

        pos = bridgeCels[1 - idx];

        Prettier.mecaWrite(BRIDGE_MSG);
        positions[playerIdx] = pos;
    }

    // * Fonda
    /** Executa la lògica de la fonda. */
    private static void executeInnCel(int playerIdx) {
        int pos = positions[playerIdx];

        if (!intContains(innCels, pos)) {
            return;
        }

        generalSkips[playerIdx] = INN_SKIP_SIZE;
        reasonOfSkip[playerIdx] = INN_REASON;

        System.out.printf(INN_MSG, Prettier.getPlayerColor(playerIdx));
    }

    // * Pou
    /** Executa la lògica de del pou. */
    private static void executeWellCel(int playerIdx) {
        int pos = positions[playerIdx];

        if (!intContains(wellCels, pos)) {
            return;
        }

        cleanWell();
        wellSkips[playerIdx] = WELL_SKIP_SIZE;
        reasonOfSkip[playerIdx] = WELL_REASON;

        System.out.printf(WELL_MSG, Prettier.getPlayerColor(playerIdx));
    }

    private static void cleanWell() {
        for (int i = 0; i < wellSkips.length; i++) {
            if (wellSkips[i] > 0) {
                wellSkips[i] = 0;
                reasonOfSkip[i] = "";
            }
        }
    }

    // * Laberint
    /** Executa la lògica del laberint. */
    private static void executeMazeCel(int playerIdx) {
        int pos = positions[playerIdx];

        if (!intContains(mazeCels, pos)) {
            return;
        }

        positions[playerIdx] = MAZE_RETURN_CEL;

        System.out.printf(MAZE_MSG, Prettier.getPlayerColor(playerIdx));
    }

    // * Presó
    /** Executa la lògica de la presó. */
    private static void executePrisonCel(int playerIdx) {
        int pos = positions[playerIdx];

        if (!intContains(prisonCels, pos)) {
            return;
        }

        generalSkips[playerIdx] = PRISON_SKIP_SIZE;
        reasonOfSkip[playerIdx] = PRISON_REASON;

        System.out.printf(PRISON_MSG, Prettier.getPlayerColor(playerIdx));
    }

    // * Mort
    /** Executa la lògica de la mort. */
    private static void executeDeathCel(int playerIdx) {
        int pos = positions[playerIdx];

        if (!intContains(deathCels, pos)) {
            return;
        }

        positions[playerIdx] = DEATH_RETURN_CEL;

        System.out.printf(DEATH_MSG, Prettier.getPlayerColor(playerIdx));
    }

    // #endregion
}
