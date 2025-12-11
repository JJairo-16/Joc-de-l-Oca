package utils.game;

import static utils.game.SpecialCelsProperties.*;
import static utils.ArrayMethods.*;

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

    /** Executa la casella especial. */
    public static boolean executeSpecialCel(int playerIdx) {
        int cel = positions[playerIdx];
        int type = getSpecialCelType(cel);
        System.out.println();

        boolean update = true;
        if (type > 0) {
            specialMsg(cel, CEL_NAMES[type - 1]);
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

        if (type < 0 || type >= EXTRA_MOVES.length) {
            return 0;
        }

        return EXTRA_MOVES[type];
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

    // #region Lògica de les cel·les especials
    // * Oca
    /** Executa la lògica de la oca. */
    private static void executeGooseCel(int playerIdx) {
        int pos = positions[playerIdx];

        int idx = getIntIdx(GOOSE_CELS, pos);
        if (idx < 0 || idx == GOOSE_CELS.length - 1) {
            return;
        }

        pos = GOOSE_CELS[idx + 1];

        Prettier.mecaWrite(GOOSE_MSG);
        positions[playerIdx] = pos;
    }

    // * Pont
    /** Executa la lògica del pont. */
    private static void executeBridgeCel(int playerIdx) {
        int pos = positions[playerIdx];

        int idx = getIntIdx(BRIDGE_CELS, pos);
        if (idx < 0) {
            return;
        }

        pos = BRIDGE_CELS[1 - idx];

        Prettier.mecaWrite(BRIDGE_MSG);
        positions[playerIdx] = pos;
    }

    // * Fonda
    /** Executa la lògica de la fonda. */
    private static void executeInnCel(int playerIdx) {
        int pos = positions[playerIdx];

        if (!intContains(INN_CELS, pos)) {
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

        if (!intContains(WELL_CELS, pos)) {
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

        if (!intContains(MAZE_CELS, pos)) {
            return;
        }

        positions[playerIdx] = MAZE_RETURN_CEL;

        System.out.printf(MAZE_MSG, Prettier.getPlayerColor(playerIdx));
    }

    // * Presó
    /** Executa la lògica de la presó. */
    private static void executePrisonCel(int playerIdx) {
        int pos = positions[playerIdx];

        if (!intContains(PRISON_CELS, pos)) {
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

        if (!intContains(DEATH_CELS, pos)) {
            return;
        }

        positions[playerIdx] = DEATH_RETURN_CEL;

        System.out.printf(DEATH_MSG, Prettier.getPlayerColor(playerIdx));
    }

    // #endregion
}
