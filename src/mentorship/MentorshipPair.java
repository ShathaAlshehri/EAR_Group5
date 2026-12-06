package mentorship;

import java.util.ArrayList;
import java.util.List;

public class MentorshipPair {
    private int pairID;
    private Student student;
    private Mentor mentor;
    private List<Session> sessions;
    
    public MentorshipPair(int pairID, Student student, Mentor mentor) {
        this.pairID = pairID;
        this.student = student;
        this.mentor = mentor;
        this.sessions = new ArrayList<>();
    }

    public int getPairID() {
        return pairID;
    }

    public Student getStudent() {
        return student;
    }

    public Mentor getMentor() {
        return mentor;
    }

    public List<Session> getSessions() {
        return sessions;
    }
    
    
}

