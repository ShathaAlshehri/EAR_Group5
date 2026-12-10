package mentorship;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class User {
    // a user with 3 active strikes is blocked. 
    public static final int MAX_STRIKES = 3;
    public static final String ACTIVE = "Active";
    public static final String BLOCKED = "Blocked";
    
    private int userID;
    private String name;
    private String accountStatus; //(active or blocked)
    
    private List<Strike> strikes;

    public User(int userID, String name) {
        this.userID = userID;
        this.name = name;
        this.accountStatus = ACTIVE;
        this.strikes = new ArrayList<>();
    }
   
    // for when a strike is issued,blocks the account when the limit is reached 
    public void receiveStrike(Strike strike) {
        strikes.add(strike);
        if (getActiveStrikes() >= MAX_STRIKES) {
            blockAccount();
        }
    }
    // counts only strikes whose status is Active, so a removed strike stops counting by itself 
    public int getActiveStrikes() {
        int count = 0;
        for (Strike s : strikes) {
            if ("Active".equals(s.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public void blockAccount() {
        this.accountStatus = BLOCKED;
    }

    public void unblockAccount() {
       this.accountStatus = ACTIVE;
    }
    
    public boolean isBlocked() {
        return BLOCKED.equals(accountStatus);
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

    public int getUserID() {
        return userID;
    }

    public List<Strike> getStrikes() {
        return Collections.unmodifiableList(strikes);
    }
    
    
    
}
