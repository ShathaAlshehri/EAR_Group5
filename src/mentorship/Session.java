package mentorship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Session {
    private String status; // (Scheduled, Cancelled, Completed)
    private String studentAttendance;
    private String mentorAttendance;
    
    private MentorshipPair pair;    
    private AvailabilitySlot slot;  
    private List<Strike> strikes;   
    
    public Session(MentorshipPair pair, AvailabilitySlot slot) {
        this.pair = pair;
        this.slot = slot;
        this.status = "Scheduled";
        this.strikes = new ArrayList<>();
    }
    public void recordAttendance(String studentAttendance, String mentorAttendance) {
        if (!"Scheduled".equals(status)) {
            throw new IllegalStateException("Attendance can only be recorded for a scheduled session");
        }
        boolean studentValid = "Attended".equals(studentAttendance) || "Missed".equals(studentAttendance);
        boolean mentorValid = "Attended".equals(mentorAttendance) || "Missed".equals(mentorAttendance);
        if (!studentValid || !mentorValid) {
            throw new IllegalArgumentException("Attendance must be \"Attended\" or \"Missed\"");
        }

        this.studentAttendance = studentAttendance;
        this.mentorAttendance = mentorAttendance;
        this.status = "Completed";

        User[] participants = { pair.getStudent(), pair.getMentor() };
        String[] outcomes = { studentAttendance, mentorAttendance };

        for (int i = 0; i < participants.length; i++) {
            if (outcomes[i].equals("Missed")) {
                User user = participants[i];
                Strike strike = new Strike(user, LocalDateTime.now());
                strikes.add(strike);
                user.getStrikes().add(strike);

                if (user.getActiveStrikes() >= 3) {
                    user.blockAccount();
                }
            }
        }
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

