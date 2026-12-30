import java.util.Scanner;

public class VotingMachine {
    private VoterRegistration voterRegistration;
    private CandidateRegistration candidateRegistration;

    public VotingMachine(VoterRegistration voters, CandidateRegistration candidates) {
        voterRegistration = voters;
        candidateRegistration = candidates;
    }

    public void castVote(Scanner scanner) {
        System.out.print("Enter voter ID: ");
        int voterId = readInteger(scanner);
        if (!voterRegistration.isRegistered(voterId)) {
            System.out.println("Voter is not registered.");
            return;
        }

        Voter voter = voterRegistration.getVoterById(voterId);
        if (voter.isVotingStatus()) {
            System.out.println("This voter has already voted.");
            return;
        }

        System.out.print("Enter candidate ID: ");
        int candidateId = readInteger(scanner);
        if (!candidateRegistration.isRegistered(candidateId)) {
            System.out.println("Candidate is not registered.");
            return;
        }

        candidateRegistration.getCandidateById(candidateId).addVote();
        voter.markAsVoted();
        System.out.println("Vote recorded.");
    }

    private int readInteger(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            System.out.println("Enter a valid number.");
            return -1;
        }
    }
}
