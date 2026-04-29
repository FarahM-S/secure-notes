import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);

    User user = new User();
    Notes notes = new Notes();

    boolean running = true;

    while (running) {
        System.out.println("\n___HUVUDMENY___");
        System.out.println("1. Registrera dig");
        System.out.println("2. Logga in");
        System.out.println("3. Avsluta");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.println("Skapa ett användarnamn:");
            String username = scanner.nextLine();

            System.out.println("Skapa ett lösenord:");
            String password = scanner.nextLine();

            boolean created = user.register(username, password);

            if (created) {
                System.out.println("Användare skapad!");
            } else {
                System.out.println("Kunde inte skapa användare.");
            }

        } else if (choice == 2) {
            System.out.println("Skriv in ditt användarnamn:");
            String username = scanner.nextLine();

            System.out.println("Skriv in ditt lösenord:");
            String password = scanner.nextLine();

            int userId = user.login(username, password);

            if (userId != -1) {

                System.out.println("Inloggning lyckades!");

                boolean loggedIn = true;

                while (loggedIn) {
                    System.out.println("\n___MENY___");
                    System.out.println("1. Skapa en ny anteckning");
                    System.out.println("2. Visa alla mina anteckningar");
                    System.out.println("3. Logga ut");

                    int userChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (userChoice == 1) {
                        System.out.println("Anteckna:");
                        String note = scanner.nextLine();
                        notes.addNote(userId, note);
                        System.out.println("Anteckning sparad!");

                    } else if (userChoice == 2) {
                        System.out.println("\n___DINA ANTECKNINGAR___");

                        for (String n : notes.getNotes(userId)) {
                            System.out.println("- " + n);
                        }

                    } else if (userChoice == 3) {
                        loggedIn = false;
                        System.out.println("Du har loggat ut.");

                    } else {
                        System.out.println("Ogiltigt val.");
                    }
                }

            } else {
                System.out.println("Fel användarnamn eller lösenord.");
            }

        } else if (choice == 3) {
            running = false;
            System.out.println("Program avslutas.");

        } else {
            System.out.println("Ogiltigt val.");
        }
    }

    scanner.close();
}