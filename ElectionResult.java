import java.util.List;

public class ElectionResult {
    private final CandidateRegistration candidateRegistration;

    public ElectionResult(CandidateRegistration candidateRegistration) {
        this.candidateRegistration = candidateRegistration;
    }

    public int getTotalVotes() {
        int totalVotes = 0;
        for (Candidate candidate : candidateRegistration.getCandidates()) {
            totalVotes += candidate.getVoteCount();
        }
        return totalVotes;
    }

    public void displayResult() {
        List<Candidate> candidates = candidateRegistration.getCandidates();
        if (candidates.isEmpty()) {
            System.out.println("No candidates are registered.");
            return;
        }

        System.out.println("\nElection Results");
        for (Candidate candidate : candidates) {
            System.out.println(candidate.getName() + " (" + candidate.getPartyName()
                    + "): " + candidate.getVoteCount() + " vote(s)");
        }
        System.out.println("Total votes: " + getTotalVotes());
    }
}
