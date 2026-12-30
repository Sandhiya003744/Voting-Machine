import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VoterRegistration {
    private final List<Voter> voters = new ArrayList<>();

    public void registerVoter(Scanner scanner) {
        System.out.print("Enter voter ID: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException exception) {
            System.out.println("Please enter a number.");
            return;
        }

        if (id <= 0) {
            System.out.println("ID must be greater than zero.");
            return;
        }
        if (isRegistered(id)) {
            System.out.println("This ID is already registered.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter mobile number: ");
        String mobileNo = scanner.nextLine().trim();
        if (name.isEmpty() || mobileNo.isEmpty()) {
            System.out.println("Name and mobile number are required.");
            return;
        }

        voters.add(new Voter(id, name, mobileNo));
        System.out.println("Voter registered.");
    }

    public boolean isRegistered(int id) {
        return getVoterById(id) != null;
    }

    public Voter getVoterById(int id) {
        for (Voter voter : voters) {
            if (voter.getVoterId() == id) {
                return voter;
            }
        }
        return null;
    }

    public void displayVoters() {
        if (voters.isEmpty()) {
            System.out.println("No voters registered.");
            return;
        }
        for (Voter voter : voters) {
            System.out.println(voter.getVoterId() + " - " + voter.getName()
                    + " - " + voter.getMobileNo()
                    + " - Voted: " + voter.isVotingStatus());
        }
    }
}
