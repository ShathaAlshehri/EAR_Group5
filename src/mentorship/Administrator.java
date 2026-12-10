package mentorship;

import java.util.ArrayList;
import java.util.List;

public class Administrator extends User {

    public Administrator(int userID, String name) {
        super(userID, name);
    }

    // goes through all appeals and keeps only the ones still waiting
    public List<Appeal> viewPendingAppeals(List<Appeal> allAppeals) {
        List<Appeal> pending = new ArrayList<>();
        for (Appeal a : allAppeals) {
            if (a.getStatus().equals("Pending")) {
                pending.add(a);
            }
        }
        return pending;
    }

    public void approveAppeal(Appeal appeal, String justification) {
        appeal.approve(justification);
        appeal.setReviewedBy(this);
        notifyAppellant(appeal);
    }

    public void rejectAppeal(Appeal appeal, String justification) {
        appeal.reject(justification);
        appeal.setReviewedBy(this);
        notifyAppellant(appeal);
    }

    // tells the student or mentor what the verdict was
    private void notifyAppellant(Appeal appeal) {
        String name = appeal.getStrike().getUser().getName();
        System.out.println("Notification to " + name + ": your appeal was "
                + appeal.getStatus() + ". Admin note: " + appeal.getJustification());
    }
}