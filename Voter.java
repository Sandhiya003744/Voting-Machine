public class Voter {
    private int voterId;
    private String name;
    private String mobileNo;
    private boolean votingStatus;

    public Voter(int voterId, String name, String mobileNo) {
        this.voterId = voterId;
        this.name = name;
        this.mobileNo = mobileNo;
        this.votingStatus = false;
    }

    public int getVoterId() {
        return voterId;
    }

    public void setVoterId(int voterId) {
        this.voterId = voterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public boolean isVotingStatus() {
        return votingStatus;
    }

    public void setVotingStatus(boolean votingStatus) {
        this.votingStatus = votingStatus;
    }

    public void markAsVoted() {
        votingStatus = true;
    }
}
