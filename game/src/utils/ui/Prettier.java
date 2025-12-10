package utils.ui;

import static utils.ui.Ansi.*;

public class Prettier {
    private Prettier() {
    }

    private static final String INFO_ICO = CYAN + BOLD + "[i]" + RESET;
    private static final String WARN_ICO = ORANGE + BOLD + "[WARN]" + RESET;
    private static final String ERROR_ICO = RED + BOLD + "[ERR]" + RESET;

    public static void info(String message) {
        System.out.printf("%n%s %s%n%n", INFO_ICO, message);
    }

    public static void warn(String message) {
        System.out.printf("%n%s %s%n%n", WARN_ICO, message);
    }

    public static void error(String message) {
        System.out.printf("%n%s %s%n%n", ERROR_ICO, message);
    }

    public static void printTitle(String title) {
        String baseFormat = BOLD + MAGENTA;
        System.out.printf("%s== %s ==%s%n", baseFormat, title, RESET);
    }

    // #region Jugadors
    // * Plantilla dels jugadors
    private static String[] playerNames;
    private static String[] playersColors = new String[] {
            BOLD + GREEN + "%s" + RESET,
            BOLD + RED + "%s" + RESET,
            BOLD + YELLOW + "%s" + RESET,
            BOLD + CYAN + "%s" + RESET
    };

    /** Carrega els jugadors. */
    public static void loadPlayers(String[] playerNamesInput) {
        playerNames = playerNamesInput;
    }

    public static String getPlayerFormat(int i, String input) {
        return String.format(playersColors[i], input);
    }

    public static String getPlayerColor(int i) {
        String name = playerNames[i];
        return String.format(playersColors[i], name);
    }

    // #endregion

    public static void mecaWrite(String input, int timeSleep) {
        if (input == null) {
            return;
        }

        int i = 0;
        do {

            char ch = input.charAt(i);

            if (ch == '\n' || ch == '\r') {
                System.out.print(ch);
                i++;
                continue;
            }

            // * Detectar inici d'un codi ANSI
            if (ch == '\u001B' && i + 1 < input.length() && input.charAt(i + 1) == '[') {
                StringBuilder ansi = new StringBuilder();
                ansi.append(ch); // ? ESC
                ansi.append(input.charAt(i + 1)); // ? [

                i += 2;

                // * Llegir fins el final de l'ANSI
                while (i < input.length()) {
                    char c = input.charAt(i);
                    ansi.append(c);
                    if (Character.isLetter(c)) {
                        i++;
                        break;
                    }
                    i++;
                }

                // * Escriure el codi ANSI sense retard
                System.out.print(ansi.toString());
                continue;
            }

            // * Escriure caràcter normal amb animació
            System.out.print(ch);
            i++;

            try {
                Thread.sleep(timeSleep);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } while (i < input.length());
    }

    public static void mecaWrite(String input) {
        mecaWrite(input, 40);
    }

}
