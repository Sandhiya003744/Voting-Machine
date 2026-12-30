import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CandidateRegistration {
    private List<Candidate> candidates = new ArrayList<>();

    public void registerCandidate(Scanner scanner) {
        System.out.print("Enter candidate ID: ");
        int id = readInteger(scanner);
        if (id <= 0 || getCandidateById(id) != null) {
            System.out.println("Invalid or already registered ID.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter party name: ");
        String partyName = scanner.nextLine().trim();
        if (name.isEmpty() || partyName.isEmpty()) {
            System.out.println("Name and party name are required.");
            return;
        }

        candidates.add(new Candidate(id, name, partyName));
        System.out.println("Candidate registered.");
    }

    public boolean isRegistered(int id) {
        return getCandidateById(id) != null;
    }

    public Candidate getCandidateById(int id) {
        for (Candidate candidate : candidates) {
            if (candidate.getCandidateId() == id) {
                return candidate;
            }
        }
        return null;
    }

    public List<Candidate> getCandidates() {
        return new ArrayList<>(candidates);
    }

    public void displayCandidates() {
        if (candidates.isEmpty()) {
            System.out.println("No candidates registered.");
            return;
        }
        for (Candidate candidate : candidates) {
            System.out.println(candidate.getCandidateId() + " - " + candidate.getName()
                    + " - " + candidate.getPartyName()
                    + " - Votes: " + candidate.getVoteCount());
        }
    }

    private int readInteger(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            return -1;
        }
    }
}
