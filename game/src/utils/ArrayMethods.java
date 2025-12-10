package utils;

public class ArrayMethods {
    private ArrayMethods() {}

    /**
     * Contains per arrays de tipus String[].
     * 
     * @param arr → Array en el que buscar.
     * @param searched → Element buscat.
     */
    public static boolean stringContains(String[] arr, String searched) {
        if (arr == null || arr.length == 0) {
            return false;
        }
        
        String normalizedSearched = searched.trim();

        for (String e : arr) {
            if (e == null) {
                continue;
            }
            
            if (e.trim().equalsIgnoreCase(normalizedSearched)) {
                return true;
            }
        }

        return false;
    }

    /** Obtenir l'index d'un element. */
    public static int getIntIdx(int[] arr, int searched) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == searched) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Contains per arrays de tipus int[].
     * 
     * @param arr → Array en el que buscar.
     * @param searched → Element buscat.
     */
    public static boolean intContains(int[] arr, int searched) {
        return getIntIdx(arr, searched) >= 0;
    }
}