import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VoterRegistration voters = new VoterRegistration();
        CandidateRegistration candidates = new CandidateRegistration();
        ElectionResult results = new ElectionResult(candidates);

        while (true) {
            System.out.println("\n1. Register voter");
            System.out.println("2. Display voters");
            System.out.println("3. Register candidate");
            System.out.println("4. Display candidates");
            System.out.println("5. Display results");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Enter a number.");
                continue;
            }

            if (choice == 1) {
                voters.registerVoter(scanner);
            } else if (choice == 2) {
                voters.displayVoters();
            } else if (choice == 3) {
                candidates.registerCandidate(scanner);
            } else if (choice == 4) {
                candidates.displayCandidates();
            } else if (choice == 5) {
                results.displayResult();
            } else if (choice == 6) {
                scanner.close();
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
