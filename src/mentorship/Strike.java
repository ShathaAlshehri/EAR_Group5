package mentorship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Strike {
    private LocalDateTime issueDate;
    private String status; // "Active", "Removed"
    private User user;
    private List<Appeal> appeals;

    public Strike(User user, LocalDateTime issueDate) {
        this.user = user;
        this.issueDate = issueDate;
        this.status = "Active";
        this.appeals = new ArrayList<>();
    }

    // only an approved appeal should call this
    public void removeStrike() {
        this.status = "Removed";
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public User getUser() {
        return user;
    }

    public List<Appeal> getAppeals() {
        return appeals;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}