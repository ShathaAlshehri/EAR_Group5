package mentorship;

import java.util.ArrayList;
import java.util.List;

public abstract class User {
    private int userID;
    private String name;
    private String accountStatus; //e.g., "Active","Blocked"
    
    private List<Strike> strikes;

    public User(int userID, String name) {
        this.userID = userID;
        this.name = name;
        this.accountStatus = "Active";
        this.strikes = new ArrayList<>();
    }
    
    public int getActiveStrikeCount() {
        throw new UnsupportedOperationException("TODO");
    }

    public void block() {
        throw new UnsupportedOperationException("TODO");
    }

    public void unblock() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public int getUserID() {
        return userID;
    }

    public List<Strike> getStrikes() {
        return strikes;
    }
    
    
    
}
