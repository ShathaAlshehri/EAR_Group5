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

    // the student or mentor sends the appeal to the admin
    public void submitAppeal() {
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("The appeal needs a reason.");
        }
        if (!strike.getStatus().equals("Active")) {
            throw new IllegalStateException("Only an active strike can be appealed.");
        }
        // only one pending appeal for each strike
        for (Appeal other : strike.getAppeals()) {
            if (other.getStatus().equals("Pending")) {
                throw new IllegalStateException("This strike already has a pending appeal.");
            }
        }
        strike.getAppeals().add(this);
    }

    // approved: the strike is removed, and the account may open again
    public void approve(String justification) {
        if (!status.equals("Pending")) {
            throw new IllegalStateException("Only a pending appeal can be approved.");
        }
        if (justification == null || justification.trim().isEmpty()) {
            throw new IllegalArgumentException("The admin must write a justification.");
        }
        this.justification = justification;
        this.status = "Approved";
        strike.removeStrike();

        // if the user has less than 3 active strikes now, open the account again
        User user = strike.getUser();
        if (user.isBlocked() && user.getActiveStrikes() < 3) {
            user.unblockAccount();
        }
    }

    // rejected: the appeal is closed but the strike stays active
    public void reject(String justification) {
        if (!status.equals("Pending")) {
            throw new IllegalStateException("Only a pending appeal can be rejected.");
        }
        if (justification == null || justification.trim().isEmpty()) {
            throw new IllegalArgumentException("The admin must write a justification.");
        }
        this.justification = justification;
        this.status = "Rejected";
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