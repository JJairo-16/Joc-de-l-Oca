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
}