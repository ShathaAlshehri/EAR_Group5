package mentorship;

public class Appeal {
    private String reason;
    private String status; // "Pending", "Approved", "Rejected"
    private String justification;
    private Strike strike;
    private Administrator reviewedBy;
    
    public Appeal(Strike strike, String reason) {
        this.strike = strike;
        this.reason = reason;
        this.status = "Pending";
    }
    
    public void submitAppeal() {
        throw new UnsupportedOperationException("TODO");
    }

    public void approve(String justification) {
        throw new UnsupportedOperationException("TODO");
    }

    public void reject(String justification) {
        throw new UnsupportedOperationException("TODO");
    }

    public String getReason() {
        return reason;
    }

    public Strike getStrike() {
        return strike;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getJustification() {
        return justification;
    }

    public void setJustification(String justification) {
        this.justification = justification;
    }

    public Administrator getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(Administrator reviewedBy) {
        this.reviewedBy = reviewedBy;
    }
    
    
}
