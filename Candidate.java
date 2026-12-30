public class Candidate {
    private int candidateId;
    private String name;
    private int voteCount;
    private String partyName;

    public Candidate(int candidateId, String name, String partyName) {
        this.candidateId = candidateId;
        this.name = name;
        this.partyName = partyName;
        this.voteCount = 0;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public void addVote() {
        voteCount++;
    }
}
