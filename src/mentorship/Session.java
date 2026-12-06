package mentorship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Session {
    private String status; // "Scheduled", "Cancelled", "Completed"
    private String studentAttendance;
    private String mentorAttendance;
    
    private MentorshipPair pair;    // MentorshipPair (1) has (*) Session
    private AvailabilitySlot slot;  // Session (0..1) holds (1) AvailabilitySlot
    private List<Strike> strikes;   // Session (1) causes (0..2) Strike
    
    public Session(MentorshipPair pair, AvailabilitySlot slot) {
        this.pair = pair;
        this.slot = slot;
        this.status = "Scheduled";
        this.strikes = new ArrayList<>();
    }
    public void recordAttendance(String studentAttendance, String mentorAttendance) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean canChange(LocalDateTime now) {
        throw new UnsupportedOperationException("TODO");
    }

    public void reschedule(AvailabilitySlot newSlot, LocalDateTime now) {
        throw new UnsupportedOperationException("TODO");
    }

    public void cancel(LocalDateTime now) {
        throw new UnsupportedOperationException("TODO");
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStudentAttendance() {
        return studentAttendance;
    }

    public void setStudentAttendance(String studentAttendance) {
        this.studentAttendance = studentAttendance;
    }

    public String getMentorAttendance() {
        return mentorAttendance;
    }

    public void setMentorAttendance(String mentorAttendance) {
        this.mentorAttendance = mentorAttendance;
    }

    public AvailabilitySlot getSlot() {
        return slot;
    }

    public void setSlot(AvailabilitySlot slot) {
        this.slot = slot;
    }

    public MentorshipPair getPair() {
        return pair;
    }

    public List<Strike> getStrikes() {
        return strikes;
    }
    
    
}

