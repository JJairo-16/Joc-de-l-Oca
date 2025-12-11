package utils;

public class ArrayMethods {
    private ArrayMethods() {
    }

    /**
     * Contains per arrays de tipus String[].
     * 
     * @param arr      → Array en el que buscar.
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
     * @param arr      → Array en el que buscar.
     * @param searched → Element buscat.
     */
    public static boolean intContains(int[] arr, int searched) {
        return getIntIdx(arr, searched) >= 0;
    }

    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    public static int count(int[] arr, int searched) {
        int count = 0;
        for (int value : arr) {
            if (value == searched)
                count++;
        }

        return count;
    }

    public static int[] countAndGetIndex(int[] arr, int searched) {
        int count = count(arr, searched);
        int[] result = new int[count];

        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == searched) {
                result[idx++] = i;
            }
        }

        return result;
    }
}