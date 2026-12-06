package mentorship;

import java.util.List;

public class Administrator extends User {
    public Administrator(int userID, String name) {
        super(userID, name);
    }

    public List<Appeal> viewPendingAppeals(List<Appeal> allAppeals) {
        throw new UnsupportedOperationException("TODO");
    }

    public void approveAppeal(Appeal appeal, String justification) {
        throw new UnsupportedOperationException("TODO");
    }

    public void rejectAppeal(Appeal appeal, String justification) {
        throw new UnsupportedOperationException("TODO");
    }
}

