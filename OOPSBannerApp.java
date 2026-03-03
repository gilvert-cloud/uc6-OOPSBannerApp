/**
 * OOPSBannerApp - UC6
 *
 * Refactored banner application using
 * static helper methods to generate
 * ASCII character patterns.
 *
 * Demonstrates modular design and DRY principle.
 */
public class OOPSBannerApp {

    /**
     * Entry point of the application.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {

        // Build patterns using helper methods
        String[] O = buildO();
        String[] P = buildP();
        String[] S = buildS();

        // Render banner
        printBanner(O, O, P, S);
    }

    /**
     * Helper method to build letter O pattern
     */
    private static String[] buildO() {
        return new String[]{
            "  *****  ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            "  *****  "
        };
    }

    /**
     * Helper method to build letter P pattern
     */
    private static String[] buildP() {
        return new String[]{
            " ******* ",
            " *     * ",
            " *     * ",
            " ******* ",
            " *       ",
            " *       ",
            " *       "
        };
    }

    /**
     * Helper method to build letter S pattern
     */
    private static String[] buildS() {
        return new String[]{
            "  *****  ",
            " *     * ",
            " *       ",
            "  *****  ",
            "       * ",
            " *     * ",
            "  *****  "
        };
    }

    /**
     * Prints the banner using loop-based rendering
     */
    private static void printBanner(String[]... letters) {

        for (int row = 0; row < 7; row++) {
            for (String[] letter : letters) {
                System.out.print(letter[row] + "  ");
            }
            System.out.println();
        }
    }
}
