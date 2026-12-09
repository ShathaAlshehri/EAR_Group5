package mentorship;

import java.util.ArrayList;
import java.util.List;

public abstract class User {
    
    private int userID;
    private String name;
    private String accountStatus; //(active or blocked)
    
    private List<Strike> strikes;

    public User(int userID, String name) {
        this.userID = userID;
        this.name = name;
        this.accountStatus = "Active";
        this.strikes = new ArrayList<>();
    }
    
    public int getActiveStrikes() {
        int count = 0;
        for (Strike s : strikes) {
            if (s.getStatus().equals("Active")) {
                count++;
            }
        }
        return count;
    }

    public void blockAccount() {
        this.accountStatus = "Blocked";
    }

    public void unblockAccount() {
       this.accountStatus = "Active";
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
