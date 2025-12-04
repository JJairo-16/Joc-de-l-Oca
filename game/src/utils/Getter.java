package utils;

import java.util.Scanner;
import utils.ui.Prettier;

public class Getter {
    private Getter() {}

    private static Scanner scanner = new Scanner(System.in);

    public static int getNumberOfPlayers(int minNum, int maxNum) {
        String input;
        int value = 0;
        
        boolean loop = true;

        while (loop) {
            System.out.print("Introdueixi el nombre de jugadors, si us plau: ");
            input = scanner.nextLine();

            if (input.isBlank()) {
                Prettier.warn("El nombre de jugadors no pot estar en blanc. Si us plau, torni a intentar-ho.");
                continue;
            }

            input = input.trim();

            try {
                value = Integer.parseInt(input);

                if (value < minNum || value > maxNum) {
                    String text = String.format("El nombre de jugadors introduït està fora del rang permès (de %d a %d jugadors). Si us plau, torni a intentar-ho.", minNum, maxNum);
                    Prettier.warn(text);
                } else {
                    loop = false;
                }

            } catch (NumberFormatException e) {
                Prettier.warn("El nombre de jugadors ha de ser un nombre enter vàlid. Si us plau, torni a intentar-ho.");
            } catch (Exception e) {
                Prettier.warn("Ha ocorregut un error desconegut. Si us plau, torni a intentar-ho.");
            }
        }
        
        return value;
    }

    public static String getPlayerName(int minLen, int maxLen, int idx, String[] arr) {
        String input = "";
        int len;

        boolean loop = true;

        while (loop) {
            System.out.printf("Introdueixi el nom del jugador %d, si us plau: ", idx);
            input = scanner.nextLine();

            if (input.isBlank()) {
                Prettier.warn("El nom del jugador no pot estar en blanc. Si us plau, torni a intentar-ho.");
                continue;
            }

            len = input.length();
            if (len < minLen || len > maxLen) {
                String text = String.format("La longitud del nom introduït està fora del rang permès (de %d a %d caràcters). Si us plau, torni a intentar-ho.", minLen, maxLen);
                Prettier.warn(text);
            } else if (ArrayMethods.stringContains(arr, input)) {
                Prettier.warn("El nom introduït ja es troba en la partida. Si us plau, torni a intentar-ho.");
            } else {
                loop = false;
            }
        }

        return input;
    }

    public static String getPlayerName(int minLen, int maxLen, int idx) {
        return getPlayerName(minLen, maxLen, idx, new String[0]);
    }
}
