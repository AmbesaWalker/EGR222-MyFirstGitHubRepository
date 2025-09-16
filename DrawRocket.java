public class DrawRocket {
    public static final int SIZE = 3; // Controls rocket scaling

    public static void main(String[] args) {
        cone();
        line();
        bodyTop();
        bodyBottom();
        line();
        bodyBottom();
        bodyTop();
        line();
        cone();
    }

    // Top/bottom cone
    public static void cone() {
        for (int line = 1; line <= SIZE * 2 - 1; line++) {
            // spaces
            for (int space = 1; space <= SIZE * 2 - 1 - line; space++) {
                System.out.print(" ");
            }
            // forward slashes
            for (int slash = 1; slash <= line; slash++) {
                System.out.print("/");
            }
            // center +*
            System.out.print("*++*");
            // backslashes
            for (int slash = 1; slash <= line; slash++) {
                System.out.print("\\");
            }
            System.out.println();
        }
    }

    // Divider line
    public static void line() {
        System.out.print("**");
        for (int i = 1; i <= SIZE * 2; i++) {
            System.out.print("=+");
        }
        System.out.println("**");
    }

    // Top half (/\ /\ /\ pattern growing)
    public static void bodyBottom() {
        for (int row = 1; row <= SIZE; row++) {
            System.out.print("||");
            // left dots
            for (int dot = 1; dot <= SIZE - row; dot++) {
                System.out.print(".");
            }
            // left pattern
            for (int i = 1; i <= row; i++) {
                System.out.print("/\\");
            }
            // middle dots
            for (int dot = 1; dot <= (SIZE - row) * 2; dot++) {
                System.out.print(".");
            }
            // right pattern
            for (int i = 1; i <= row; i++) {
                System.out.print("/\\");
            }
            // right dots
            for (int dot = 1; dot <= SIZE - row; dot++) {
                System.out.print(".");
            }
            System.out.println("||");
        }
    }

    // Bottom half (\/ \/ \/ pattern shrinking)
    public static void bodyTop() {
        for (int row = SIZE; row >= 1; row--) {
            System.out.print("||");
            // left dots
            for (int dot = 1; dot <= SIZE - row; dot++) {
                System.out.print(".");
            }
            // left pattern
            for (int i = 1; i <= row; i++) {
                System.out.print("\\/");
            }
            // middle dots
            for (int dot = 1; dot <= (SIZE - row) * 2; dot++) {
                System.out.print(".");
            }
            // right pattern
            for (int i = 1; i <= row; i++) {
                System.out.print("\\/");
            }
            // right dots
            for (int dot = 1; dot <= SIZE - row; dot++) {
                System.out.print(".");
            }
            System.out.println("||");
        }
    }
}