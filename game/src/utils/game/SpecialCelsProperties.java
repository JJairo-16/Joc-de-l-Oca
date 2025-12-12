package utils.game;

import static utils.ArrayMethods.intContains;
import static utils.ui.Ansi.*;

public class SpecialCelsProperties {
    private SpecialCelsProperties() {}

    // * Oca
    protected static final int[] GOOSE_CELS = new int[] { 5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59, 63 };

    public static final int GOOSE_EXTRA_MOVES = 1;

    public static final String GOOSE_NAME = BOLD + CYAN + "OCA!!" + RESET;
    public static final String GOOSE_MSG = "D'oca a oca i tir perquè em toca.\n";

    // * Pont
    protected static final int[] BRIDGE_CELS = new int[] { 6, 12 };

    public static final int BRIDGE_EXTRA_MOVES = 1;

    public static final String BRIDGE_NAME = BOLD + BLUE + "Pont" + RESET;
    public static final String BRIDGE_MSG = "De pont a pont i tir perquè em porta el corrent.\n";

    // * Fonda
    protected static final int[] INN_CELS = { 19 };

    public static final int INN_SKIP_SIZE = 1;
    public static final String INN_REASON = "s'ha caigut en la fonda";

    public static final String INN_NAME = BOLD + RED + "Fonda" + RESET;
    public static final String INN_MSG = "%s es queda " + INN_SKIP_SIZE + " torn sense tirar.%n";

    // * Pou
    protected static final int[] WELL_CELS = { 31 };

    public static final int WELL_SKIP_SIZE = 2;
    public static final String WELL_REASON = "s'ha caigut al pou";

    public static final String WELL_NAME = BOLD + RED + "Pou" + RESET;
    public static final String WELL_MSG = "%s es queda " + WELL_SKIP_SIZE + " torns sense tirar.%n";

    // * Laberint
    protected static final int[] MAZE_CELS = new int[] { 42 };

    public static final int MAZE_RETURN_CEL = 39;

    public static final String MAZE_NAME = BOLD + ORANGE + "Laberint" + RESET;
    public static final String MAZE_MSG = "%s s'ha perdut i ha acabat en la cel·la " + MAZE_RETURN_CEL + ".%n";

    // * Presó
    protected static final int[] PRISON_CELS = new int[] { 52 };

    public static final int PRISON_SKIP_SIZE = 3;
    public static final String PRISON_REASON = "ha sigut arrestat per error, " + PRISON_SKIP_SIZE + " torns sense tirar.%n";

    public static final String PRISON_NAME = BOLD + RED + "La presó" + RESET;
    public static final String PRISON_MSG = "%s es queda " + PRISON_SKIP_SIZE + " torns sense tirar.%n";
    
    // * Mort
    protected static final int[] DEATH_CELS = new int[] { 58 };

    public static final int DEATH_RETURN_CEL = 0;

    public static final String DEATH_NAME = BOLD + ORANGE + "La mort" + RESET;
    public static final String DEATH_MSG = "%s ha mort; tindrà de tornar a començar. :(%n";

    // * General
    protected static final int[][] CEL_TYPES = new int[][] {
            GOOSE_CELS,
            BRIDGE_CELS,
            INN_CELS,
            WELL_CELS,
            MAZE_CELS,
            PRISON_CELS,
            DEATH_CELS
    };

    protected static final String[] CEL_NAMES = new String[] {
            GOOSE_NAME,
            BRIDGE_NAME,
            INN_NAME,
            WELL_NAME,
            MAZE_NAME,
            PRISON_NAME,
            DEATH_NAME
    };

    protected static final int[] EXTRA_MOVES = new int[] {
            0, // ? Cel·la normal
            GOOSE_EXTRA_MOVES,
            BRIDGE_EXTRA_MOVES,
            0, // ? Fonda
            0, // ? Pou
            0, // ? Laberint
            0, // ? Presó
            0 // ? Mort
    };

    /** Obtenir el tipus de cel·la. */
    public static int getSpecialCelType(int cel) {
        for (int i = 0; i < CEL_TYPES.length; i++) {
            if (intContains(CEL_TYPES[i], cel)) {
                return i + 1;
            }
        }

        return 0;
    }
}
