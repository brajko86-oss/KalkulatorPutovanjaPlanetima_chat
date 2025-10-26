import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- 1. Odredišni planet ---
        char planet = askChoice(scanner,
                "Odaberite odredišni planet (Mars (M) / Jupiter (J) / Saturn (S)) ili 'Q' za izlaz: ",
                new char[]{'M', 'J', 'S'});

        if (planet == 'Q') exitProgram(scanner);

        // --- 2. Status vjernosti ---
        char status = askChoice(scanner,
                "Vaš status vjernosti: Zlatni (G), Srebrni (S), Nemam ga (N) ili 'Q' za izlaz: ",
                new char[]{'G', 'S', 'N'});

        if (status == 'Q') exitProgram(scanner);

        // --- 3. Dob ---
        int dob = askInt(scanner,
                "Molimo unesite vašu dob (0–115) ili 'Q' za izlaz: ", 0, 115);

        // --- Izračun cijene ---
        double osnovnaCijena = switch (planet) {
            case 'M' -> 50000;
            case 'J' -> 80000;
            case 'S' -> 120000;
            default -> 0; // technically redundant
        };

        double popustVjernost = (status == 'G') ? osnovnaCijena*0.15 :
                (status == 'S') ? osnovnaCijena*0.10 : 0;

        double popustDob = (dob < 16) ? 5000 : (dob > 60 ? 2000 : 0);

        double ukupniPopust = popustVjernost + popustDob;
        double konacnaCijena = osnovnaCijena - ukupniPopust;

        // --- Ispis ---
        System.out.println("\n=== REZULTAT PUTOVANJA ===");
        System.out.println("Planet: " + switch (planet) {
            case 'M' -> "Mars";
            case 'J' -> "Jupiter";
            case 'S' -> "Saturn";
            default -> "Nepoznat";
        });
        System.out.println("Status vjernosti: " + switch (status) {
            case 'G' -> "Zlatni";
            case 'S' -> "Srebrni";
            case 'N' -> "Nema status";
            default -> "Nepoznat";
        });
        System.out.println("Dob: " + dob + " godina");
        System.out.println("Osnovna cijena: €" + osnovnaCijena);
        System.out.println("Ukupni popust:  €" + ukupniPopust);
        System.out.println("Konačna cijena: €" + konacnaCijena);

        scanner.close();
    }

    // --- Pomoćne metode ---
    private static char askChoice(Scanner scanner, String question, char[] allowed) {
        while (true) {
            System.out.print(question);
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Q")) return 'Q';
            if (input.length() == 1) {
                char c = input.charAt(0);
                for (char a : allowed) if (c == a) return c;
            }
            System.out.println("❌ Neispravan unos! Dozvoljeni su: "
                    + String.valueOf(allowed) + " ili Q za izlaz.\n");
        }
    }

    private static int askInt(Scanner scanner, String question, int min, int max) {
        while (true) {
            System.out.print(question);
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Q")) exitProgram(scanner);
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) return value;
                else System.out.println("❌ Broj mora biti između " + min + " i " + max + ".\n");
            } catch (NumberFormatException e) {
                System.out.println("❌ Unos mora biti broj!\n");
            }
        }
    }

    private static void exitProgram(Scanner scanner) {
        System.out.println("Izlaz iz programa... Doviđenja!");
        scanner.close();
        System.exit(0);
    }
}
