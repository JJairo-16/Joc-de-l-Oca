package utils;

import java.util.Scanner;
import utils.ui.Prettier;

public class Getter {
    private Getter() {}

    // * Eines
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Obtenir nombre de jugadors.
     * 
     * @param minNum → Nombre mínim de jugadors.
     * @param maxNum → Nombre màxim de jugadors.
     * 
     * @return Nombre de jugadors.
     */
    public static int getNumberOfPlayers(int minNum, int maxNum) {
        // * Declaració de variables
        // Input
        String input;
        int value = 0;
        
        // Bucle
        boolean loop = true;

        while (loop) {
            // * Obtenir input
            System.out.print("Introdueixi el nombre de jugadors, si us plau: ");
            input = scanner.nextLine();

            // * Validació inicial
            if (input.isBlank()) {
                Prettier.warn("El nombre de jugadors no pot estar en blanc. Si us plau, torni a intentar-ho.");
                continue;
            }

            input = input.trim();

            try { // ? Parse
                value = Integer.parseInt(input);

                if (value < minNum || value > maxNum) { // ? Fora del rang
                    String text = String.format("El nombre de jugadors introduït està fora del rang permès (de %d a %d jugadors). Si us plau, torni a intentar-ho.", minNum, maxNum);
                    Prettier.warn(text);
                } else {
                    loop = false;
                }

            } catch (NumberFormatException e) { // ? Nombre invàlid
                Prettier.warn("El nombre de jugadors ha de ser un nombre enter vàlid. Si us plau, torni a intentar-ho.");
            } catch (Exception e) { // ? Altres
                Prettier.warn("Ha ocorregut un error desconegut. Si us plau, torni a intentar-ho.");
            }
        }
        
        return value;
    }

    /**
     * Obtenir nom del jugador.
     * 
     * @param minLen → Longitud mínima del nom.
     * @param maxLen → Longitud màxima del nom.
     * @param idx → Número del jugador.
     * @param arr → Jugadors ja presents.
     * 
     * @return Nom del jugador.
     */
    public static String getPlayerName(int minLen, int maxLen, int idx, String[] arr) {
        // * Declaració de variables
        // Input
        String input = "";
        int len;

        // Bucle
        boolean loop = true;

        while (loop) {
            // * Obtenir input
            String i = Prettier.getPlayerFormat(idx - 1, "jugador " + idx);
            System.out.printf("Introdueixi el nom del %s, si us plau: ", i);
            input = scanner.nextLine();

            // * Validació inicial
            if (input.isBlank()) {
                Prettier.warn("El nom del jugador no pot estar en blanc. Si us plau, torni a intentar-ho.");
                continue;
            }

            // * Validacions
            len = input.length();
            if (len < minLen || len > maxLen) { // ? Validació de longitud
                String text = String.format("La longitud del nom introduït està fora del rang permès (de %d a %d caràcters). Si us plau, torni a intentar-ho.", minLen, maxLen);
                Prettier.warn(text);
            
            } else if (ArrayMethods.stringContains(arr, input)) { // ? Validació de repetits
                Prettier.warn("El nom introduït ja es troba en la partida. Si us plau, torni a intentar-ho.");
            
            } else {
                loop = false;
            }
        }

        return input;
    }

    /**
     * Obtenir nom del jugador.
     * 
     * @param minLen → Longitud mínima del nom.
     * @param maxLen → Longitud màxima del nom.
     * @param idx → Número del jugador.
     * 
     * @return Nom del jugador.
     */
    public static String getPlayerName(int minLen, int maxLen, int idx) {
        return getPlayerName(minLen, maxLen, idx, new String[0]);
    }

    public static void pause() {
        System.out.print("Prem enter per continuar... ");
        scanner.nextLine();
    }
}
